package controller;

import model.LibraryFacade;

public class ReturnCommand implements LibraryCommand {

    private final LibraryFacade library;
    private final String itemId;

    public ReturnCommand(LibraryFacade library, String itemId) {
        this.library = library;
        this.itemId = itemId;
    }

    @Override
    public void execute() {
        library.returnItem(itemId);
    }

    @Override
    public String describe() {
        return "RETURN " + itemId;
    }
}
