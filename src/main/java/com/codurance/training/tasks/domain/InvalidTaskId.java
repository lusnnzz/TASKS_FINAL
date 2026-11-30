package com.codurance.training.tasks.domain;

public final class InvalidTaskId extends TaskListException {
    public InvalidTaskId(String id) {
        super("Invalid task ID \"" + id + "\": only letters and digits are allowed.");
    }
}
