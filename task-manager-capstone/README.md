# CLI Task Manager

A small command-line task manager. Tasks are stored in `tasks.json` and persist between runs. It uses Python's standard library at runtime.

## Requirements

- Python 3.9 or newer
- `pytest` to run the tests

## Install

From the project directory, install the command:

```bash
python -m pip install .
```

To install it for development and run the tests:

```bash
python -m pip install -e ".[dev]"
python -m pytest
```

The `task-manager` command is available after installation. You can also run `python task_manager.py` from this directory.

## Usage

Add a task, optionally with a due date:

```bash
task-manager add "Submit project" --due 2026-12-30
```

List all tasks or filter by status and due date:

```bash
task-manager list
task-manager list --status open
task-manager list --due 2026-12-30
task-manager list --due-before 2026-12-30
task-manager list --due-after 2026-12-01
```

Complete or delete a task using its ID (shown by `list`):

```bash
task-manager complete 1
task-manager delete 1
```

Use a different data file with the global `--file` option before the subcommand:

```bash
task-manager --file ./data/tasks.json list
```

## Data and dates

Dates use the `YYYY-MM-DD` format. Due-date range filters include the boundary date. Tasks without a due date are excluded from due-date filters. The default data file is `tasks.json` in the current directory; set `TASK_MANAGER_FILE` to choose another default path.

## Tests

```bash
python -m pip install pytest
python -m pytest
```

## Publish

This directory is ready to initialize as a Git repository and push to your hosting service. After creating an empty remote repository, run:

```bash
git init
git add task_manager.py tests/test_task_manager.py pyproject.toml README.md
git commit -m "Add CLI task manager"
git branch -M main
git remote add origin <repository-url>
git push -u origin main
```
