package model;

import java.time.LocalDate;

public class Loan {

    private final Member member;
    private final LibraryItem item;
    private final LocalDate borrowedOn;
    private final LocalDate dueDate;

    public Loan(Member member, LibraryItem item, LocalDate borrowedOn, LocalDate dueDate) {
        this.member = member;
        this.item = item;
        this.borrowedOn = borrowedOn;
        this.dueDate = dueDate;
    }

    public Member getMember() {
        return member;
    }

    public LibraryItem getItem() {
        return item;
    }

    public LocalDate getBorrowedOn() {
        return borrowedOn;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }
}
