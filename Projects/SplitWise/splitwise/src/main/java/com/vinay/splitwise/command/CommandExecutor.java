package com.vinay.splitwise.command;

import java.util.ArrayList;
import java.util.List;

import com.vinay.splitwise.controllers.SettleUpController;

public class CommandExecutor {
    List<Command> commands;

    public CommandExecutor() {
        commands = new ArrayList<>();
        commands.add(new SettleUpUser(new SettleUpController()));
    }

    public void addCommand(Command command) {
        commands.add(command);
    }

    public void removeCommand(Command command) {
        commands.remove(command);
    }

    public void execute(String input) {
        for (Command command: commands) {
            if (command.match(input)) {
                command.execute(input);
                break;
            }
        }

        throw new RuntimeException("Command not found!");
    }
}
