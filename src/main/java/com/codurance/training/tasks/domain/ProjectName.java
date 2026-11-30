package com.codurance.training.tasks.domain;

public final class ProjectName {
    private final String text;

    public ProjectName(String text) {
        this.text = text;
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof ProjectName && text.equals(((ProjectName) other).text);
    }

    @Override
    public int hashCode() {
        return text.hashCode();
    }

    @Override
    public String toString() {
        return text;
    }
}
