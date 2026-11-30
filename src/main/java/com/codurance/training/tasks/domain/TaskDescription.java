package com.codurance.training.tasks.domain;

public final class TaskDescription {
    private final String text;

    public TaskDescription(String text) {
        this.text = text;
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof TaskDescription && text.equals(((TaskDescription) other).text);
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
