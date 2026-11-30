package com.codurance.training.tasks.infrastructure;

import com.codurance.training.tasks.domain.Clock;
import com.codurance.training.tasks.domain.Day;
import java.time.LocalDate;

public final class SystemClock implements Clock {
    @Override
    public Day today() {
        return new Day(LocalDate.now());
    }
}
