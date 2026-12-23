package model.event;

import java.util.ArrayList;
import java.util.List;


public class LibraryEventPublisher implements LibrarySubject {

    private final List<LibraryObserver> observers = new ArrayList<>();

    @Override
    public void registerObserver(LibraryObserver o) {
      
        if (o != null && !observers.contains(o)) {
            observers.add(o);
        }
    }

    @Override
    public void removeObserver(LibraryObserver o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers(LibraryEvent event) {
        
        for (LibraryObserver o : observers) {
            o.update(event);
        }
    }
}
