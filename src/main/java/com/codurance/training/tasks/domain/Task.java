package com.codurance.training.tasks.domain;

import java.util.function.Consumer;

public final class Task {
    private final TaskId id;
    private final TaskDescription description;
    private Deadline deadline = Deadline.none();
    private boolean done;

    Task(TaskId id, TaskDescription description) {
        this.id = id;
        this.description = description;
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

    TaskId id() {
        return id;
    }

    TaskRecord record() {
        return new TaskRecord(id.toString(), description.toString(), done);
    }
}
