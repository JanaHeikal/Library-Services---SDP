package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LoanLedger {

    private final List<Loan> loans = new ArrayList<>();

    public Loan open(Member m, LibraryItem item, LocalDate dueDate) {
        Loan loan = new Loan(m, item, LocalDate.now(), dueDate);
        loans.add(loan);
        return loan;
    }

    public Loan close(LibraryItem item) {
        Loan found = null;
        for (Loan l : loans) {
            if (l.getItem() == item) {
                found = l;
            }
        }
        if (found == null) {
            throw new LibraryException("No open loan for " + item.getTitle());
        }
        loans.remove(found);
        return found;
    }

    
    public int countFor(Member m) {
        int count = 0;
        for (Loan l : loans) {
            if (l.getMember() == m) {
                count++;
            }
        }
        return count;
    }

    public List<Loan> listAll() {
        return new ArrayList<>(loans);
    }
}
