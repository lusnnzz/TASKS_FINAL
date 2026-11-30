package com.codurance.training.tasks.domain;

public final class InvalidDay extends TaskListException {
    public InvalidDay(String text) {
        super("Invalid date \"" + text + "\": use the format yyyy-MM-dd.");
    }
}
