package view;

import java.util.List;
import model.LibraryItem;
import model.Loan;


public class ConsoleView {

    public void showMessage(String text) {
        System.out.println(text);
    }

    public void showError(String text) {
        System.out.println("[ERROR] " + text);
    }

    public void showNotice(String text) {
        System.out.println("[NOTICE] " + text);
    }

    public void showCatalog(List<LibraryItem> items) {
        System.out.println("--- Catalog ---");
        for (LibraryItem i : items) {
            System.out.println(i.getId() + " | " + i.getTitle() + " | " + i.getType()
                    + " | " + i.getStateName() + " | waiting: " + i.getQueueSize());
        }
    }

    public void showLoans(List<Loan> loans) {
        System.out.println("--- Current loans ---");
        if (loans.isEmpty()) {
            System.out.println("(none)");
        }
        for (Loan l : loans) {
            System.out.println(l.getMember().getName() + " -> " + l.getItem().getTitle()
                    + " | due " + l.getDueDate() + " | " + l.getMember().getPolicyName());
        }
    }

    public void showAuditLog(List<String> lines) {
        System.out.println("--- Audit log ---");
        for (String line : lines) {
            System.out.println(line);
        }
    }

    public void showCommandHistory(List<String> lines) {
        System.out.println("--- Command history ---");
        for (int i = 0; i < lines.size(); i++) {
            System.out.println((i + 1) + ". " + lines.get(i));
        }
    }
}
