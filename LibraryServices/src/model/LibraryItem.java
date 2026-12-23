package model;

import java.util.ArrayDeque;
import java.util.Deque;
import model.state.AvailableState;
import model.state.ItemState;


public class LibraryItem {

    private final String id;
    private final String title;
    private final ItemType type;
    private ItemState state;
    private final Deque<Member> reservations = new ArrayDeque<>();   

    public LibraryItem(String id, String title, ItemType type) {
        this.id = id;
        this.title = title;
        this.type = type;
        this.state = new AvailableState(this);    
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public ItemType getType() {
        return type;
    }

    public String getStateName() {
        return state.name();
    }

  
    public Member getHolder() {
        return state.holder();
    }

    public int getQueueSize() {
        return reservations.size();
    }

  
    public void setState(ItemState state) {
        this.state = state;
    }

  
    public void borrow(Member m) {
        state.borrow(m);
    }

    public void giveBack() {
        state.giveBack();
    }

    public void reserve(Member m) {
        state.reserve(m);
    }

    public void cancelReservation(Member m) {
        state.cancelReservation(m);
    }

   
    public void addReservation(Member m) {
        if (reservations.contains(m)) {
            throw new LibraryException(m.getName() + " already reserved this item");
        }
        reservations.addLast(m);
    }

    public void removeReservation(Member m) {
        boolean removed = reservations.remove(m);
        if (!removed) {
            throw new LibraryException(m.getName() + " has no reservation for this item");
        }
    }

   
    public Member pollNextReservation() {
        return reservations.pollFirst();
    }

   
    public Member peekNextReservation() {
        return reservations.peekFirst();
    }
}
