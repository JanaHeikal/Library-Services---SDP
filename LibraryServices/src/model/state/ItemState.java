package model.state;

import model.Member;


public interface ItemState {

    void borrow(Member m);

    void giveBack();

    void reserve(Member m);

    void cancelReservation(Member m);

    String name();

    default Member holder() {
        return null;
    }
}
