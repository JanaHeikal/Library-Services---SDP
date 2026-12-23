package controller;

import model.LibraryFacade;

public class CancelReservationCommand implements LibraryCommand {

    private final LibraryFacade library;
    private final String memberId;
    private final String itemId;

    public CancelReservationCommand(LibraryFacade library, String memberId, String itemId) {
        this.library = library;
        this.memberId = memberId;
        this.itemId = itemId;
    }

    @Override
    public void execute() {
        library.cancelReservation(memberId, itemId);
    }

    @Override
    public String describe() {
        return "CANCEL RESERVATION " + memberId + " -> " + itemId;
    }
}
