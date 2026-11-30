package com.codurance.training.tasks.infrastructure;

import com.codurance.training.tasks.domain.ByProject;
import com.codurance.training.tasks.domain.Clock;
import com.codurance.training.tasks.domain.Day;
import com.codurance.training.tasks.domain.DueToday;
import com.codurance.training.tasks.domain.ProjectName;
import com.codurance.training.tasks.domain.Projects;
import com.codurance.training.tasks.domain.TaskDescription;
import com.codurance.training.tasks.domain.TaskId;
import com.codurance.training.tasks.domain.TaskListException;
import java.io.PrintWriter;

final class CommandInterpreter {
    private static final String ID_OPTION = "--id=";

    private final Projects projects = new Projects();
    private final PrintWriter out;
    private final ReportPrinter printer;
    private final Clock clock;

    CommandInterpreter(PrintWriter out, Clock clock) {
        this.out = out;
        this.clock = clock;
        this.printer = new ReportPrinter(out);
    }

    void execute(String commandLine) {
        String[] commandRest = commandLine.split(" ", 2);
        String command = commandRest[0];
        try {
            switch (command) {
                case "show":
                    printer.print(projects.report(new ByProject()));
                    break;
                case "add":
                    add(commandRest[1]);
                    break;
                case "check":
                    projects.check(new TaskId(commandRest[1]));
                    break;
                case "uncheck":
                    projects.uncheck(new TaskId(commandRest[1]));
                    break;
                case "deadline":
                    deadline(commandRest[1]);
                    break;
                case "delete":
                    projects.delete(new TaskId(commandRest[1]));
                    break;
                case "today":
                    printer.print(projects.report(new DueToday(clock)));
                    break;
                case "help":
                    help();
                    break;
                default:
                    error(command);
                    break;
            }
        } catch (TaskListException e) {
            out.println(e.getMessage());
        }
    }

    private void add(String commandLine) {
        String[] subcommandRest = commandLine.split(" ", 2);
        String subcommand = subcommandRest[0];
        if (subcommand.equals("project")) {
            projects.addProject(new ProjectName(subcommandRest[1]));
        } else if (subcommand.equals("task")) {
            String[] projectTask = subcommandRest[1].split(" ", 2);
            addTask(new ProjectName(projectTask[0]), projectTask[1]);
        }
    }

    private void addTask(ProjectName project, String idAndDescription) {
        if (idAndDescription.startsWith(ID_OPTION)) {
            String[] idDescription = idAndDescription.substring(ID_OPTION.length()).split(" ", 2);
            projects.addTask(project, new TaskId(idDescription[0]), new TaskDescription(idDescription[1]));
        } else {
            projects.addTask(project, new TaskDescription(idAndDescription));
        }
    }

    private void deadline(String commandLine) {
        String[] idDate = commandLine.split(" ", 2);
        projects.deadline(new TaskId(idDate[0]), new Day(idDate[1]));
    }

    private void help() {
        out.println("Commands:");
        out.println("  show");
        out.println("  add project <project name>");
        out.println("  add task <project name> [--id=<task ID>] <task description>");
        out.println("  check <task ID>");
        out.println("  uncheck <task ID>");
        out.println("  deadline <task ID> <date>");
        out.println("  delete <task ID>");
        out.println("  today");
        out.println();
    }

    private void error(String command) {
        out.printf("I don't know what the command \"%s\" is.", command);
        out.println();
    }
}
