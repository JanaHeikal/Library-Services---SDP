package model;

import java.time.LocalDate;
import java.util.List;
import model.event.EventType;
import model.event.LibraryEvent;
import model.event.LibraryEventPublisher;


public class LibraryFacade {

    private final Catalog catalog = new Catalog();
    private final MemberRegistry members = new MemberRegistry();
    private final LoanLedger loans = new LoanLedger();
    private final LibraryEventPublisher publisher;    // OBSERVER subject

    public LibraryFacade(LibraryEventPublisher publisher) {
        this.publisher = publisher;
    }

    public void addMember(Member m) {
        members.register(m);
    }

    public void addItem(LibraryItem item) {
        catalog.add(item);
    }

    
    public List<LibraryItem> listCatalog(String memberId) {
        members.find(memberId);
        return catalog.listAll();
    }

  
    public List<LibraryItem> searchCatalog(String memberId, String keyword) {
        members.find(memberId);
        return catalog.search(keyword);
    }

    public List<Loan> listLoans() {
        return loans.listAll();
    }

    public Loan borrowItem(String memberId, String itemId) {
        Member m = members.find(memberId);
        LibraryItem item = catalog.find(itemId);

       
        if (!m.canBorrow(loans.countFor(m))) {
            throw new LibraryException(m.getName() + " reached the loan limit of " + m.getPolicyName());
        }

       
        item.borrow(m);

        
        LocalDate due = m.dueDate(LocalDate.now());
        Loan loan = loans.open(m, item, due);

       
        publish(EventType.BORROWED, m, item,
                "You borrowed '" + item.getTitle() + "', due " + loan.getDueDate());
        return loan;
    }

    public void returnItem(String itemId) {
        LibraryItem item = catalog.find(itemId);

      
        Member next = item.peekNextReservation();

       
        item.giveBack();
        Loan loan = loans.close(item);

        publish(EventType.RETURNED, loan.getMember(), item,
                "You returned '" + item.getTitle() + "'");

       
        if (next != null) {
            publish(EventType.HOLD_READY, next, item,
                    "'" + item.getTitle() + "' is now held for you, borrow it now");
        }
    }

    public void reserveItem(String memberId, String itemId) {
        Member m = members.find(memberId);
        LibraryItem item = catalog.find(itemId);

        
        item.reserve(m);

        publish(EventType.RESERVED, m, item,
                "You are number " + item.getQueueSize() + " in the waiting line for '" + item.getTitle() + "'");
    }

    public void cancelReservation(String memberId, String itemId) {
        Member m = members.find(memberId);
        LibraryItem item = catalog.find(itemId);

        Member holderBefore = item.getHolder();    

        item.cancelReservation(m);

        publish(EventType.RESERVATION_CANCELLED, m, item,
                "Your reservation for '" + item.getTitle() + "' was cancelled");

      
        Member holderNow = item.getHolder();
        if (holderNow != null && holderNow != holderBefore) {
            publish(EventType.HOLD_READY, holderNow, item,
                    "'" + item.getTitle() + "' is now held for you, borrow it now");
        }
    }

    private void publish(EventType type, Member m, LibraryItem item, String message) {
        LibraryEvent event = new LibraryEvent(type, m.getName(), item.getTitle(), message);
        publisher.notifyObservers(event);
    }
}
