package com.codurance.training.tasks;

import com.codurance.training.tasks.domain.Clock;
import com.codurance.training.tasks.infrastructure.ConsoleApplication;
import com.codurance.training.tasks.infrastructure.SystemClock;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public final class TaskList {
    private final ConsoleApplication application;

    public static void main(String[] args) throws Exception {
        new TaskList().run();
    }

    public TaskList() {
        this(new BufferedReader(new InputStreamReader(System.in)), new PrintWriter(System.out));
    }

    public TaskList(BufferedReader in, PrintWriter out) {
        this(in, out, new SystemClock());
    }

    public TaskList(BufferedReader in, PrintWriter out, Clock clock) {
        this.application = new ConsoleApplication(in, out, clock);
    }

    public void run() {
        application.run();
    }
}
