package controller;

import model.LibraryFacade;

public class ReserveCommand implements LibraryCommand {

    private final LibraryFacade library;
    private final String memberId;
    private final String itemId;

    public ReserveCommand(LibraryFacade library, String memberId, String itemId) {
        this.library = library;
        this.memberId = memberId;
        this.itemId = itemId;
    }
    
    @Override
    public void execute() {
        library.reserveItem(memberId, itemId);
    }

    @Override
    public String describe() {
        return "RESERVE " + memberId + " -> " + itemId;
    }
}
