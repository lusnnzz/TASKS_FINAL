package com.codurance.training.tasks.infrastructure;

import com.codurance.training.tasks.domain.Clock;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;

public final class ConsoleApplication {
    private static final String QUIT = "quit";

    private final BufferedReader in;
    private final PrintWriter out;
    private final CommandInterpreter interpreter;

    public ConsoleApplication(BufferedReader in, PrintWriter out, Clock clock) {
        this.in = in;
        this.out = out;
        this.interpreter = new CommandInterpreter(out, clock);
    }

    public void run() {
        while (true) {
            out.print("> ");
            out.flush();
            String command;
            try {
                command = in.readLine();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            if (command.equals(QUIT)) {
                break;
            }
            interpreter.execute(command);
        }
    }
}
