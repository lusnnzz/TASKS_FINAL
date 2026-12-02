package com.codurance.training.tasks.domain;

import java.util.function.Consumer;

public final class Task {
    private final TaskId id;
    private final TaskDescription description;
    private final Day createdOn;
    private Deadline deadline = Deadline.none();
    private boolean done;

    Task(TaskId id, TaskDescription description, Day createdOn) {
        this.id = id;
        this.description = description;
        this.createdOn = createdOn;
        this.done = false;
    }

    void check() {
        done = true;
    }

    void uncheck() {
        done = false;
    }

    void dueOn(Day day) {
        deadline = new Deadline(day);
    }

    void ifPendingDueOn(Day day, Consumer<TaskRecord> action) {
        if (!done) {
            deadline.ifDueOn(day, () -> action.accept(record()));
        }
    }

    Day createdOn() {
        return createdOn;
    }

    Deadline deadline() {
        return deadline;
    }

    TaskId id() {
        return id;
    }

    TaskRecord record() {
        return new TaskRecord(id.toString(), description.toString(), done);
    }
}
