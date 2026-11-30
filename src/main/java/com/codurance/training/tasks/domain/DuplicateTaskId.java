package com.codurance.training.tasks.domain;

public final class DuplicateTaskId extends TaskListException {
    public DuplicateTaskId(TaskId id) {
        super("A task with an ID of " + id + " already exists.");
    }
}
