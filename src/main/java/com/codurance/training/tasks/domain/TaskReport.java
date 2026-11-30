package com.codurance.training.tasks.domain;

import java.util.List;

/** Registro de solo lectura: el resultado de una vista, listo para que la infraestructura lo muestre. */
public final class TaskReport {
    private final List<ReportSection> sections;

    TaskReport(List<ReportSection> sections) {
        this.sections = sections;
    }

    public List<ReportSection> sections() {
        return sections;
    }
}
