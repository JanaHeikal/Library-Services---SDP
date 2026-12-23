package model.policy;

import java.time.LocalDate;

public class FacultyPolicy implements BorrowingPolicy {

    @Override
    public boolean canBorrow(int currentLoans) {
        return currentLoans < 10;
    }

    @Override
    public LocalDate dueDate(LocalDate borrowedOn) {
        return borrowedOn.plusDays(30);
    }

    @Override
    public String name() {
        return "Faculty (30 days, max 10)";
    }
}
