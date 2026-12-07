package com.vinay.splitwise.command;

public interface Command {
    public boolean match(String input);
    public void execute(String input);
}
