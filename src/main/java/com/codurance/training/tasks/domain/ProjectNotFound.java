package com.codurance.training.tasks.domain;

public final class ProjectNotFound extends TaskListException {
    public ProjectNotFound(ProjectName name) {
        super("Could not find a project with the name \"" + name + "\".");
    }
}
