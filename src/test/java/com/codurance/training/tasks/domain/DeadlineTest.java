package com.codurance.training.tasks.domain;

import org.junit.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

public final class DeadlineTest {
    @Test
    public void earlier_deadlines_come_first() {
        Deadline early = new Deadline(new Day("2026-12-01"));
        Deadline late = new Deadline(new Day("2026-12-02"));
        assertThat(early.compareTo(late) < 0, is(true));
    }

    @Test
    public void no_deadline_comes_after_any_deadline() {
        Deadline some = new Deadline(new Day("2999-12-31"));
        assertThat(Deadline.none().compareTo(some) > 0, is(true));
        assertThat(some.compareTo(Deadline.none()) < 0, is(true));
    }
}
