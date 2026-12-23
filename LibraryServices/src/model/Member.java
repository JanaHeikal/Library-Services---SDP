package model;

import java.time.LocalDate;
import model.policy.BorrowingPolicy;

public class Member {

    private final String id;
    private final String name;
    private BorrowingPolicy policy;     

    public Member(String id, String name, BorrowingPolicy policy) {
        this.id = id;
        this.name = name;
        this.policy = policy;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPolicyName() {
        return policy.name();
    }

    public void setPolicy(BorrowingPolicy policy) {
        this.policy = policy;
    }

  
    public boolean canBorrow(int currentLoans) {
        return policy.canBorrow(currentLoans);
    }

    public LocalDate dueDate(LocalDate borrowedOn) {
        return policy.dueDate(borrowedOn);
    }
}
