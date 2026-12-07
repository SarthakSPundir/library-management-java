import java.util.*;

public class Library {
    private final Map<String, LibraryItem> items = new LinkedHashMap<>();

    public boolean addItem(LibraryItem item) {
        return items.putIfAbsent(item.getId(), item) == null;
    }

    public LibraryItem findById(String id) {
        return items.get(id);
    }

    public boolean borrowItem(String id) {
        LibraryItem item = findById(id);
        if (item == null) return false;
        return items.get(id).borrow();
    }

    public boolean returnItem(String id) {
        LibraryItem item = findById(id);
        if (item == null) return false;
        return items.get(id).returnItem();
    }

    public List<LibraryItem> getAvailableItems() {
        List<LibraryItem> availableItems = new ArrayList<>();
        for (LibraryItem item : items.values()) {
            if (item.isAvailable()) {
                availableItems.add(item);
            }
        }
        return availableItems;
    }

    public int size() {
        return items.size();
    }

}