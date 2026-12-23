package model.state;

import model.LibraryException;
import model.LibraryItem;
import model.Member;

public class OnHoldState implements ItemState {

    private final LibraryItem item;    
    private final Member holder;     

    public OnHoldState(LibraryItem item, Member holder) {
        this.item = item;
        this.holder = holder;
    }

    @Override
    public void borrow(Member m) {
        if (m != holder) {
            throw new LibraryException("Item is on hold for " + holder.getName());
        }
        item.setState(new OnLoanState(item, m));
    }

    @Override
    public void giveBack() {
        throw new LibraryException("Item is not on loan");
    }

    @Override
    public void reserve(Member m) {
        if (m == holder) {
            throw new LibraryException("Item is already held for you");
        }
        item.addReservation(m);
    }

    @Override
    public void cancelReservation(Member m) {
        if (m == holder) {
            // the holder gives up: pass the hold to the next member, or free the item
            Member next = item.pollNextReservation();
            if (next == null) {
                item.setState(new AvailableState(item));
            } else {
                item.setState(new OnHoldState(item, next));
            }
        } else {
            item.removeReservation(m);
        }
    }

    @Override
    public String name() {
        return "ON_HOLD";
    }

    @Override
    public Member holder() {
        return holder;
    }
}
