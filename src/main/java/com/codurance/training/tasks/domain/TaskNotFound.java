package com.codurance.training.tasks.domain;

public final class TaskNotFound extends TaskListException {
    public TaskNotFound(TaskId id) {
        super("Could not find a task with an ID of " + id + ".");
    }
}
