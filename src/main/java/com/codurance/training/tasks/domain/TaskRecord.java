package com.codurance.training.tasks.domain;

/** Registro de solo lectura para entregar datos a la infraestructura. Sin comportamiento de negocio. */
public final class TaskRecord {
    private final String id;
    private final String description;
    private final boolean done;

    TaskRecord(String id, String description, boolean done) {
        this.id = id;
        this.description = description;
        this.done = done;
    }

    public String id() {
        return id;
    }

    public String description() {
        return description;
    }

    public boolean done() {
        return done;
    }
}
