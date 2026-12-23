package model.event;


public interface LibrarySubject {

    void registerObserver(LibraryObserver o);

    void removeObserver(LibraryObserver o);

    void notifyObservers(LibraryEvent event);
}
