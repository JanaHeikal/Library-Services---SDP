package model.policy;

import java.time.LocalDate;


public interface BorrowingPolicy {

    boolean canBorrow(int currentLoans);

    LocalDate dueDate(LocalDate borrowedOn);

    String name();
}
