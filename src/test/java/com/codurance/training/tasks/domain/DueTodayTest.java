package com.codurance.training.tasks.domain;

import org.junit.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

public final class DueTodayTest {
    private final Projects projects = new Projects();
    private final Clock clock = new Clock() {
        @Override
        public Day today() {
            return new Day("2026-11-30");
        }
    };

    @Test
    public void includes_only_pending_tasks_with_todays_deadline() {
        projects.addProject(new ProjectName("p"));
        projects.addTask(new ProjectName("p"), new TaskDescription("due today"));
        projects.addTask(new ProjectName("p"), new TaskDescription("due tomorrow"));
        projects.addTask(new ProjectName("p"), new TaskDescription("done today"));
        projects.addTask(new ProjectName("p"), new TaskDescription("no deadline"));
        projects.deadline(new TaskId("1"), new Day("2026-11-30"));
        projects.deadline(new TaskId("2"), new Day("2026-12-01"));
        projects.deadline(new TaskId("3"), new Day("2026-11-30"));
        projects.check(new TaskId("3"));

        TaskReport report = projects.report(new DueToday(clock));

        assertThat(report.sections().size(), is(1));
        assertThat(report.sections().get(0).tasks().size(), is(1));
        assertThat(report.sections().get(0).tasks().get(0).description(), is("due today"));
    }

    @Test
    public void has_no_sections_when_nothing_is_due() {
        assertThat(projects.report(new DueToday(clock)).sections().isEmpty(), is(true));
    }
}
