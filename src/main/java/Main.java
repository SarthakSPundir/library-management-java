import java.util.List;

public class Main {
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
        System.out.println("Borrow ISBN-1 (1st): " + library.borrowItem("ISBN-1"));
        System.out.println("Borrow ISBN-1 (2nd): " + library.borrowItem("ISBN-1"));

        // 4. Unknown id: should return false, not crash
        System.out.println("Borrow UNKNOWN-99: " + library.borrowItem("UNKNOWN-99"));

        // 5. Find by id
        System.out.println("Find EISBN-1: " + library.findById("EISBN-1"));
        System.out.println("Find NOPE: " + library.findById("NOPE"));

        // 6. Available items while ISBN-1 is out
        System.out.println("Available while ISBN-1 is borrowed:");
        List<LibraryItem> available = library.getAvailableItems();
        for (LibraryItem item : available) {
            System.out.println("  " + item);
        }

        // 7. Return it and check again
        System.out.println("Return ISBN-1: " + library.returnItem("ISBN-1"));
        System.out.println("Return ISBN-1 again: " + library.returnItem("ISBN-1"));
        System.out.println("Available count now: " + library.getAvailableItems().size());
    }
}