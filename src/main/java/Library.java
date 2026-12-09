import java.util.*;

public class Library {
    private final Map<String, LibraryItem> items = new LinkedHashMap<>();

    public boolean addItem(LibraryItem item) {
        return items.putIfAbsent(item.getId(), item) == null;
    }

    public LibraryItem findById(String id) {
        return items.get(id);
    }

    public LibraryItem getById(String id) {
        if (!items.containsKey(id)) {
            throw new ItemNotFoundException(id);
        }
        return items.get(id);
    }

    public void borrowItem(String id) {
        LibraryItem item = getById(id);
        if (!item.borrow()) {
            throw new ItemNotAvailableException(id);
        }
    }

    public void returnItem(String id) {
        LibraryItem item = getById(id);
        if (!item.returnItem()) {
            throw new ItemNotBorrowedException(id);
        }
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