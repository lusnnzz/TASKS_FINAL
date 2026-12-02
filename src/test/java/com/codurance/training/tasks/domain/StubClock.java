package com.codurance.training.tasks.domain;

final class StubClock implements Clock {
    private Day today;

    StubClock(String isoDate) {
        this.today = new Day(isoDate);
    }

    void setToday(String isoDate) {
        this.today = new Day(isoDate);
    }

    @Override
    public Day today() {
        return today;
    }
}
