package controller;

import model.LibraryFacade;

public class BorrowCommand implements LibraryCommand {

    private final LibraryFacade library;    
    private final String memberId;
    private final String itemId;

    public BorrowCommand(LibraryFacade library, String memberId, String itemId) {
        this.library = library;
        this.memberId = memberId;
        this.itemId = itemId;
    }
    
    @Override
    public void execute() {
        library.borrowItem(memberId, itemId);
    }
    
    @Override 
    public String describe() {
        return "BORROW " + memberId + " -> " + itemId;
    }
}
