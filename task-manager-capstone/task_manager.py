"""A small command-line task manager backed by a JSON file."""

import argparse
import json
import os
import sys
import tempfile
from datetime import date
from pathlib import Path


DEFAULT_TASKS_FILE = Path(os.environ.get("TASK_MANAGER_FILE", "tasks.json"))


def load_tasks(path=DEFAULT_TASKS_FILE):
    """Load tasks from JSON, treating a missing file as an empty task list."""
    try:
        with Path(path).open(encoding="utf-8") as file:
            tasks = json.load(file)
    except FileNotFoundError:
        return []
    except (OSError, json.JSONDecodeError) as exc:
        raise ValueError(f"Cannot read task file {path}: {exc}") from exc
    if not isinstance(tasks, list) or any(not isinstance(task, dict) for task in tasks):
        raise ValueError(f"Task file {path} must contain a JSON list of tasks.")
    return tasks


def save_tasks(tasks, path=DEFAULT_TASKS_FILE):
    """Write tasks atomically so an interrupted save does not corrupt the file."""
    path = Path(path)
    path.parent.mkdir(parents=True, exist_ok=True)
    temp_name = None
    try:
        with tempfile.NamedTemporaryFile(
            "w", encoding="utf-8", dir=path.parent, delete=False
        ) as file:
            temp_name = file.name
            json.dump(tasks, file, indent=2, ensure_ascii=False)
            file.write("\n")
        os.replace(temp_name, path)
    finally:
        if temp_name and os.path.exists(temp_name):
            os.unlink(temp_name)


def parse_date(value):
    """Parse a date in YYYY-MM-DD format for argparse arguments."""
    try:
        return date.fromisoformat(value).isoformat()
    except ValueError as exc:
        raise argparse.ArgumentTypeError("date must use YYYY-MM-DD format") from exc


def add_task(tasks, title, due=None):
    """Add a task and return it."""
    task = {
        "id": max((item.get("id", 0) for item in tasks), default=0) + 1,
        "title": title.strip(),
        "status": "open",
        "due": due,
    }
    tasks.append(task)
    return task


def filter_tasks(tasks, status=None, due=None, due_before=None, due_after=None):
    """Return tasks matching all supplied status and due-date filters."""
    result = []
    for task in tasks:
        task_due = task.get("due")
        if status and task.get("status") != status:
            continue
        if due and task_due != due:
            continue
        if due_before and (not task_due or task_due > due_before):
            continue
        if due_after and (not task_due or task_due < due_after):
            continue
        result.append(task)
    return result


def build_parser():
    parser = argparse.ArgumentParser(
        prog="task-manager", description="Manage tasks from the command line."
    )
    parser.add_argument(
        "--file", type=Path, default=DEFAULT_TASKS_FILE,
        help="task data file (default: tasks.json, or TASK_MANAGER_FILE)",
    )
    commands = parser.add_subparsers(dest="command", required=True)

    add = commands.add_parser("add", help="add a task")
    add.add_argument("title", help="task description")
    add.add_argument("--due", type=parse_date, help="due date (YYYY-MM-DD)")

    listing = commands.add_parser("list", help="list tasks")
    listing.add_argument("--status", choices=("open", "done"), help="filter by status")
    listing.add_argument("--due", type=parse_date, help="filter by exact due date")
    listing.add_argument("--due-before", type=parse_date, help="include due dates on or before this date")
    listing.add_argument("--due-after", type=parse_date, help="include due dates on or after this date")

    complete = commands.add_parser("complete", help="mark a task as done")
    complete.add_argument("id", type=int, help="task ID")

    delete = commands.add_parser("delete", help="delete a task")
    delete.add_argument("id", type=int, help="task ID")
    return parser


def main(argv=None):
    parser = build_parser()
    args = parser.parse_args(argv)
    try:
        tasks = load_tasks(args.file)
        if args.command == "add":
            if not args.title.strip():
                parser.error("task title cannot be empty")
            task = add_task(tasks, args.title, args.due)
            save_tasks(tasks, args.file)
            print(f"Added task {task['id']}: {task['title']}")
        elif args.command == "list":
            matches = filter_tasks(
                tasks, args.status, args.due, args.due_before, args.due_after
            )
            if not matches:
                print("No matching tasks.")
            for task in matches:
                due_text = f" | due {task['due']}" if task.get("due") else ""
                print(f"{task['id']} [{task['status']}] {task['title']}{due_text}")
        elif args.command == "complete":
            task = next((item for item in tasks if item.get("id") == args.id), None)
            if task is None:
                print(f"Task {args.id} not found.", file=sys.stderr)
                return 1
            task["status"] = "done"
            save_tasks(tasks, args.file)
            print(f"Completed task {args.id}.")
        elif args.command == "delete":
            updated = [item for item in tasks if item.get("id") != args.id]
            if len(updated) == len(tasks):
                print(f"Task {args.id} not found.", file=sys.stderr)
                return 1
            save_tasks(updated, args.file)
            print(f"Deleted task {args.id}.")
    except ValueError as exc:
        print(exc, file=sys.stderr)
        return 1
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
