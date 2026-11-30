package com.codurance.training.tasks.infrastructure;

import com.codurance.training.tasks.domain.ReportSection;
import com.codurance.training.tasks.domain.TaskRecord;
import com.codurance.training.tasks.domain.TaskReport;
import java.io.PrintWriter;

final class ReportPrinter {
    private final PrintWriter out;

    ReportPrinter(PrintWriter out) {
        this.out = out;
    }

    void print(TaskReport report) {
        for (ReportSection section : report.sections()) {
            out.println(section.title());
            for (TaskRecord task : section.tasks()) {
                out.printf("    [%c] %s: %s%n", (task.done() ? 'x' : ' '), task.id(), task.description());
            }
            out.println();
        }
    }
}
