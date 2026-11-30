package com.codurance.training.tasks.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class DueToday implements TaskView {
    private final Clock clock;

    public DueToday(Clock clock) {
        this.clock = clock;
    }

    @Override
    public TaskReport arrange(Projects projects) {
        Day today = clock.today();
        List<TaskRecord> due = new ArrayList<>();
        projects.forEachTask(task -> task.ifPendingDueOn(today, due::add));
        if (due.isEmpty()) {
            return new TaskReport(Collections.<ReportSection>emptyList());
        }
        return new TaskReport(Collections.singletonList(new ReportSection("Due today", due)));
    }
}
