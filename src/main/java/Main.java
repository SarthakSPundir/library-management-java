import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {
    private static void tryBorrow(Library library, String id) {
        try {
            library.borrowItem(id);
            System.out.println("Borrow " + id + ": success");
        } catch (ItemNotFoundException | ItemNotAvailableException e) {    // multi-catch ✅
            System.out.println("Borrow " + id + ": failed - " + e.getMessage());
        } finally {
            System.out.println("  (borrow attempt for " + id + " finished)");  // finally ✅
        }
    }

    private static void tryReturn(Library library, String id) {
        try {
            library.returnItem(id);
            System.out.println("Return " + id + ": success");
        } catch (ItemNotFoundException | ItemNotBorrowedException e) {
            System.out.println("Return " + id + ": failed - " + e.getMessage());
        } finally {
            System.out.println("  (return attempt for " + id + " finished)");
        }
    }

    public static void main(String[] args) {
        Library library = new Library();

        // 1. Add items
        System.out.println("Add ISBN-1: " + library.addItem(new Book("Clean Code", "Robert Martin", "ISBN-1", 464)));
        System.out.println("Add ISBN-2: " + library.addItem(new Book("Sapiens", "Yuval Harari", "ISBN-2", 498)));
        System.out.println("Add EISBN-1: " + library.addItem(new EBook("Effective Java", "Joshua Bloch", "EISBN-1", 412, 5.2, "PDF")));
        System.out.println("Add DVD-1: " + library.addItem(new Dvd("Interstellar", "DVD-1", 169)));

        // 2. Duplicate id: must be rejected
        System.out.println("Add duplicate ISBN-1: " + library.addItem(new Book("Fake Copy", "Someone", "ISBN-1", 100)));
        System.out.println("Library size: " + library.size());

        // 3. Borrow by id, twice
        tryBorrow(library, "ISBN-1");
        tryBorrow(library, "ISBN-1");

        // 4. Unknown id: throws Item not found exception
        tryBorrow(library, "UNKNOWN-99");

        // 5. Find by id
        System.out.println("Find EISBN-1: " + library.findById("EISBN-1"));
        System.out.println("Find NOPE: " + library.findById("NOPE"));

        // 6. Available items while ISBN-1 is out
        System.out.println("Available while ISBN-1 is borrowed: ");
        List<LibraryItem> available = library.getAvailableItems();
        for (LibraryItem item : available) {
            System.out.println("  " + item);
        }

        // 7. Return it and check again
        tryReturn(library, "ISBN-1");
        tryReturn(library, "ISBN-1");
        tryReturn(library, "NOPE-1");

        System.out.println();
        System.out.println("--- Loading from books.csv ---");
        Library csvLibrary = new Library();                      // fresh and empty, so the count is clear
        int count = CatalogLoader.loadBooks(csvLibrary, "books.csv");
        System.out.println("Loaded from CSV: " + count);
        System.out.println("CSV library size: " + csvLibrary.size());

        for (LibraryItem item : csvLibrary.getAvailableItems()) {
            System.out.println("  " + item);
        }

    }

}