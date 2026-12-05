import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
//        LibraryItem b1 = new Book("Book1", "Author 1", "ISBN1", 150);
//        LibraryItem b2 = new Book("Book1", "Author 1", "ISBN1", 150);
//        System.out.println(b1.equals(b2));
//        Set<LibraryItem> set = new HashSet<LibraryItem>();
//        set.add(b1);
//        set.add(b2);
//        System.out.println(set.size());
        List<LibraryItem> catalog = new ArrayList<>();
        LibraryItem Book1 = new Book("Book1", "Author 1", "ISBN1", 150);
        LibraryItem EBook1 = new EBook("EBook2", "Author 2", "ISBN2", 150, 100.00, "PDF");
        LibraryItem DVD1 = new Dvd("DVD1", "DVDid1", 60);
        catalog.add(Book1);
        catalog.add(EBook1);
        catalog.add(DVD1);
        for (LibraryItem item : catalog) {
            System.out.println(item.toString());
            System.out.println(item.getLoanPeriodDays());
        }
        for (LibraryItem item : catalog) {
            if (item instanceof Renewable r) {
                for (int attempt = 1; attempt <= 3; attempt++) {
                    System.out.println("Renew " + item.getTitle() + " (attempt " + attempt + "): " + r.renew());
                }
            } else {
                System.out.println(item.getTitle() + " is not renewable");
            }
        }
        System.out.println(LibraryItem.getItemCount());
    }
}
