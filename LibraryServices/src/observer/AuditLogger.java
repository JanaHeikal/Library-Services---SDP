package observer;

import java.util.ArrayList;
import java.util.List;
import model.event.LibraryEvent;
import model.event.LibraryObserver;


public class AuditLogger implements LibraryObserver {

    private final List<String> lines = new ArrayList<>();

    @Override
    public void update(LibraryEvent e) {
        String line = e.getTimeText() + " | " + e.getType() + " | "
                + e.getMemberName() + " | " + e.getItemTitle();
        lines.add(line);
    }

    public List<String> getLines() {
        return lines;
    }
}
