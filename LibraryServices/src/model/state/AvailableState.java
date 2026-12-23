package model.state;

import model.LibraryException;
import model.LibraryItem;
import model.Member;

public class AvailableState implements ItemState {

    private final LibraryItem item;    

    public AvailableState(LibraryItem item) {
        this.item = item;
    }

    @Override
    public void borrow(Member m) {
        item.setState(new OnLoanState(item, m));
    }

    @Override
    public void giveBack() {
        throw new LibraryException("Item is not on loan");
    }

    @Override
    public void reserve(Member m) {
        throw new LibraryException("Item is available, borrow it instead");
    }

    @Override
    public void cancelReservation(Member m) {
        throw new LibraryException("No reservation exists for this item");
    }
    
    @Override
    public String name() {
        return "AVAILABLE";
    }
}
