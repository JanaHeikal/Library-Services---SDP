package model.policy;

import java.time.LocalDate;

public class StudentPolicy implements BorrowingPolicy {

    @Override
    public boolean canBorrow(int currentLoans) {
        return currentLoans < 3;
    }

    @Override
    public LocalDate dueDate(LocalDate borrowedOn) {
        return borrowedOn.plusDays(14);
    }

    @Override
    public String name() {
        return "Student (14 days, max 3)";
    }
}
