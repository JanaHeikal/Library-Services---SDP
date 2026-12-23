package libraryservices;

import controller.LibraryController;
import model.ItemType;
import model.LibraryFacade;
import model.LibraryItem;
import model.Member;
import model.event.LibraryEventPublisher;
import model.policy.FacultyPolicy;
import model.policy.StudentPolicy;
import observer.AuditLogger;
import observer.MemberNotifier;
import view.ConsoleView;

public class LibraryServices {

    private static void banner(ConsoleView view, String title) {
        view.showMessage("\n=== " + title + " ===");
    }

    public static void main(String[] args) {
        // ---- wiring: the only place that knows every concrete class ----
        ConsoleView view = new ConsoleView();
        LibraryEventPublisher publisher = new LibraryEventPublisher();
        AuditLogger audit = new AuditLogger();
        publisher.registerObserver(new MemberNotifier(view));    // Observer reaction 1
        publisher.registerObserver(audit);                       // Observer reaction 2
        LibraryFacade library = new LibraryFacade(publisher);
        LibraryController controller = new LibraryController(library, view);

        banner(view, "1. SETUP: members and catalog (View -> Controller -> Facade -> Model)");
        controller.registerMember(new Member("M1", "Ali", new StudentPolicy()));
        controller.registerMember(new Member("M2", "Dr. Mona", new FacultyPolicy()));
        controller.addItem(new LibraryItem("B1", "Clean Code", ItemType.BOOK));
        controller.addItem(new LibraryItem("B2", "Design Patterns", ItemType.BOOK));
        controller.addItem(new LibraryItem("B3", "Refactoring", ItemType.BOOK));
        controller.addItem(new LibraryItem("B4", "Java Concurrency", ItemType.BOOK));
        controller.addItem(new LibraryItem("R1", "Oxford Dictionary", ItemType.REFERENCE));
        controller.showCatalog("M1");         // a member lists the catalog
        controller.search("M1", "design");    // a member searches by title
        controller.search("M9", "design");    // unknown member: rejected

        banner(view, "2. STRATEGY: same action, two borrowing policies");
        controller.borrow("M1", "B1");    // student: 14 days
        controller.borrow("M2", "B2");    // faculty: 30 days
        controller.borrow("M1", "B3");
        controller.borrow("M1", "B4");    // Ali now holds 3 items
        controller.borrow("M1", "R1");    // 4th item: rejected by the student limit

        banner(view, "3. STATE: the item's current state rejects invalid operations");
        controller.borrow("M2", "B1");    // already on loan
        controller.giveBack("R1");        // not on loan

        banner(view, "4. OBSERVER: reservation and return notify the member and fill the audit log");
        controller.reserve("M2", "B1");
        controller.reserve("M2", "B1");   // duplicate reservation
        controller.giveBack("B1");        // B1 becomes ON_HOLD for Dr. Mona
        controller.borrow("M1", "B1");    // Ali cannot take the held item
        controller.borrow("M2", "B1");    // Dr. Mona collects it

        banner(view, "4b. CANCEL a reservation");
        controller.reserve("M2", "B3");            // B3 is on loan to Ali
        controller.cancelReservation("M2", "B3");  // Dr. Mona changes her mind
        controller.cancelReservation("M2", "B3");  // nothing left to cancel: rejected

        banner(view, "5. COMMAND: history of executed requests (rejected ones are not recorded)");
        controller.showHistory();

        banner(view, "6. FINAL STATE");
        controller.showCatalog("M1");
        controller.showLoans();
        view.showAuditLog(audit.getLines());
    }
}
