package com.codurance.training.tasks.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/** Agrupa todas las tareas por una clave y muestra los grupos en el orden natural de esa clave. */
abstract class GroupedView<K extends Comparable<K>> implements TaskView {
    protected abstract K groupOf(Task task);

    @Override
    public final TaskReport arrange(Projects projects) {
        Map<K, List<TaskRecord>> groups = new TreeMap<>();
        projects.forEachTask(task ->
                groups.computeIfAbsent(groupOf(task), key -> new ArrayList<>()).add(task.record()));
        List<ReportSection> sections = new ArrayList<>();
        groups.forEach((key, records) -> sections.add(new ReportSection(key.toString(), records)));
        return new TaskReport(sections);
    }
}
