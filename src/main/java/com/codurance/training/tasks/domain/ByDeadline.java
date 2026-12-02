package com.codurance.training.tasks.domain;

public final class ByDeadline extends GroupedView<Deadline> {
    @Override
    protected Deadline groupOf(Task task) {
        return task.deadline();
    }
}
