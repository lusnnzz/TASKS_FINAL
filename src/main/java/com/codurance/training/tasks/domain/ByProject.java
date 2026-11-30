package com.codurance.training.tasks.domain;

import java.util.ArrayList;
import java.util.List;

public final class ByProject implements TaskView {
    @Override
    public TaskReport arrange(Projects projects) {
        List<ReportSection> sections = new ArrayList<>();
        projects.forEachProject(project -> sections.add(project.toSection()));
        return new TaskReport(sections);
    }
}
