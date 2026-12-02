package com.codurance.training.tasks;

import com.codurance.training.tasks.domain.Clock;
import com.codurance.training.tasks.domain.Day;

final class FixedClock implements Clock {
    private final Day today;

    FixedClock(String isoDate) {
        this.today = new Day(isoDate);
    }

    @Override
    public Day today() {
        return today;
    }
}
