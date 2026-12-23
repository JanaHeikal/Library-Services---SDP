package model.state;

import model.LibraryException;
import model.LibraryItem;
import model.Member;

public class OnLoanState implements ItemState {

    private final LibraryItem item;    
    private final Member borrower;

    public OnLoanState(LibraryItem item, Member borrower) {
        this.item = item;
        this.borrower = borrower;
    }

    @Override
    public void borrow(Member m) {
        throw new LibraryException("Item is already on loan");
    }

    @Override
    public void giveBack() {
        Member next = item.pollNextReservation();    // is anybody waiting?
        if (next == null) {
            item.setState(new AvailableState(item));
        } else {
            item.setState(new OnHoldState(item, next));
        }
    }

    @Override
    public void reserve(Member m) {
        if (m == borrower) {
            throw new LibraryException("You already hold this item");
        }
        item.addReservation(m);
    }

    @Override
    public void cancelReservation(Member m) {
        item.removeReservation(m);
    }

    @Override
    public String name() {
        return "ON_LOAN";
    }
}
