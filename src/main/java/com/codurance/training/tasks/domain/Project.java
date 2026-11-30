package com.codurance.training.tasks.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

final class Project {
    private final ProjectName name;
    private final List<Task> tasks = new ArrayList<>();

    Project(ProjectName name) {
        this.name = name;
    }

    void add(Task task) {
        tasks.add(task);
    }

    void remove(Task task) {
        tasks.remove(task);
    }

    Optional<Task> find(TaskId id) {
        return tasks.stream().filter(task -> task.id().equals(id)).findFirst();
    }

    void forEachTask(Consumer<Task> action) {
        tasks.forEach(action);
    }

    ReportSection toSection() {
        List<TaskRecord> records = new ArrayList<>();
        tasks.forEach(task -> records.add(task.record()));
        return new ReportSection(name.toString(), records);
    }
}
