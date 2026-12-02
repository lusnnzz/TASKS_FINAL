package com.codurance.training.tasks;

import com.codurance.training.tasks.domain.Clock;
import com.codurance.training.tasks.domain.Day;

/** Devuelve las fechas indicadas, una por cada consulta; cuando se acaban, repite la última. */
final class ScriptedClock implements Clock {
    private final String[] days;
    private int next = 0;

    ScriptedClock(String... days) {
        this.days = days;
    }

    @Override
    public Day today() {
        String day = days[Math.min(next, days.length - 1)];
        next++;
        return new Day(day);
    }
}
