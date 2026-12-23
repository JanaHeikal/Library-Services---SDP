package observer;

import model.event.LibraryEvent;
import model.event.LibraryObserver;
import view.ConsoleView;

public class MemberNotifier implements LibraryObserver {

    private final ConsoleView view;

    public MemberNotifier(ConsoleView view) {
        this.view = view;
    }

    @Override
    public void update(LibraryEvent e) {
        // the View prints, not the Model
        view.showNotice("To " + e.getMemberName() + ": " + e.getMessage());
    }
}
