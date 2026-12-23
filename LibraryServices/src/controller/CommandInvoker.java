package controller;

import java.util.ArrayList;
import java.util.List;


public class CommandInvoker {

    private final List<LibraryCommand> history = new ArrayList<>();

    public void run(LibraryCommand command) {
        command.execute();     
        history.add(command);
    }

    public List<LibraryCommand> getHistory() {
        return new ArrayList<>(history);
    }
}
