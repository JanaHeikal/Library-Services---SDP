package controller;

import java.util.ArrayList;
import java.util.List;
import model.LibraryException;
import model.LibraryFacade;
import model.LibraryItem;
import model.Member;
import view.ConsoleView;


public class LibraryController {

    private final LibraryFacade library;    
    private final ConsoleView view;         
    private final CommandInvoker invoker = new CommandInvoker();

    public LibraryController(LibraryFacade library, ConsoleView view) {
        this.library = library;
        this.view = view;
    }

    public void registerMember(Member m) {
        try {
            library.addMember(m);
        } catch (LibraryException e) {
            view.showError(e.getMessage());
        }
    }

    public void addItem(LibraryItem item) {
        try {
            library.addItem(item);
        } catch (LibraryException e) {
            view.showError(e.getMessage());
        }
    }

    // each of these requests becomes a Command object
    public void borrow(String memberId, String itemId) {
        run(new BorrowCommand(library, memberId, itemId));
    }

    public void giveBack(String itemId) {
        run(new ReturnCommand(library, itemId));
    }

    public void reserve(String memberId, String itemId) {
        run(new ReserveCommand(library, memberId, itemId));
    }

    public void cancelReservation(String memberId, String itemId) {
        run(new CancelReservationCommand(library, memberId, itemId));
    }

   
    public void showCatalog(String memberId) {
        try {
            view.showCatalog(library.listCatalog(memberId));
        } catch (LibraryException e) {
            view.showError(e.getMessage());
        }
    }

    public void search(String memberId, String keyword) {
        try {
            view.showCatalog(library.searchCatalog(memberId, keyword));
        } catch (LibraryException e) {
            view.showError(e.getMessage());
        }
    }

    public void showLoans() {
        view.showLoans(library.listLoans());
    }

    public void showHistory() {
        List<String> lines = new ArrayList<>();
        for (LibraryCommand c : invoker.getHistory()) {
            lines.add(c.describe());
        }
        view.showCommandHistory(lines);
    }

    // runs a command and turns an invalid operation into an error message
    private void run(LibraryCommand command) {
        try {
            invoker.run(command);
        } catch (LibraryException e) {
            view.showError(e.getMessage());
        }
    }
}
