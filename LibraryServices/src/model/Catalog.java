package model;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


public class Catalog {

    // LinkedHashMap keeps the insertion order
    private final Map<String, LibraryItem> items = new LinkedHashMap<>();

    public void add(LibraryItem item) {
        if (items.containsKey(item.getId())) {
            throw new LibraryException("Item id already exists: " + item.getId());
        }
        items.put(item.getId(), item);
    }

    public LibraryItem find(String id) {
        LibraryItem item = items.get(id);
        if (item == null) {
            throw new LibraryException("Unknown item: " + id);
        }
        return item;
    }

    // case-insensitive title search
    public List<LibraryItem> search(String keyword) {
        List<LibraryItem> found = new ArrayList<>();
        String lowerKeyword = keyword.toLowerCase();
        for (LibraryItem i : items.values()) {
            String lowerTitle = i.getTitle().toLowerCase();
            if (lowerTitle.contains(lowerKeyword)) {
                found.add(i);
            }
        }
        return found;
    }

    public List<LibraryItem> listAll() {
        return new ArrayList<>(items.values());
    }
}
