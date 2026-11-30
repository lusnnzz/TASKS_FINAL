package com.codurance.training.tasks.domain;

import java.util.List;

/** Registro de solo lectura: un título y las tareas que se muestran bajo él. */
public final class ReportSection {
    private final String title;
    private final List<TaskRecord> tasks;

    ReportSection(String title, List<TaskRecord> tasks) {
        this.title = title;
        this.tasks = tasks;
    }

    public String title() {
        return title;
    }

    public List<TaskRecord> tasks() {
        return tasks;
    }
}
