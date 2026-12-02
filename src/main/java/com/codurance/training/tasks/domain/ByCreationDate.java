package com.codurance.training.tasks.domain;

public final class ByCreationDate extends GroupedView<Day> {
    @Override
    protected Day groupOf(Task task) {
        return task.createdOn();
    }
}
