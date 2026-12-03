import json

import pytest

from task_manager import add_task, filter_tasks, load_tasks, main, save_tasks


def test_missing_file_loads_as_empty(tmp_path):
    assert load_tasks(tmp_path / "missing.json") == []


def test_broken_json_is_reported(tmp_path):
    path = tmp_path / "tasks.json"
    path.write_text("{broken", encoding="utf-8")
    with pytest.raises(ValueError, match="Cannot read task file"):
        load_tasks(path)


def test_add_and_save_round_trip(tmp_path):
    path = tmp_path / "tasks.json"
    tasks = []
    task = add_task(tasks, "Write README", "2026-12-30")
    save_tasks(tasks, path)
    assert task["id"] == 1
    assert load_tasks(path) == [task]


def test_filters_by_status_and_due_date():
    tasks = [
        {"id": 1, "title": "Soon", "status": "open", "due": "2026-12-10"},
        {"id": 2, "title": "Later", "status": "done", "due": "2026-12-30"},
        {"id": 3, "title": "No date", "status": "open", "due": None},
    ]
    assert [t["id"] for t in filter_tasks(tasks, status="open")] == [1, 3]
    assert [t["id"] for t in filter_tasks(tasks, due_before="2026-12-15")] == [1]


def test_cli_add_list_and_complete(tmp_path, capsys):
    path = str(tmp_path / "tasks.json")
    assert main(["--file", path, "add", "Prepare release", "--due", "2026-12-30"]) == 0
    assert main(["--file", path, "complete", "1"]) == 0
    assert main(["--file", path, "list", "--status", "done"]) == 0
    assert "[done] Prepare release" in capsys.readouterr().out
    assert json.loads((tmp_path / "tasks.json").read_text(encoding="utf-8"))[0]["status"] == "done"
