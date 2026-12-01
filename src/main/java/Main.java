public class Main {
    public static void main(String[] args) {
        Book b1 = new Book("Book 1", "Author 1", "ISBN 1", 122);
        Book b2 = new Book("Book 2", "Author 2");
        Book b3 = new Book("Book 3", "Author 3",  "ISBN 3", 205);

        System.out.println("Borrow attempt 1: " + (b1.borrow() ? "success" : "failed, already borrowed"));
        System.out.println("Borrow attempt 2: " + (b1.borrow() ? "success" : "failed, already borrowed"));

        System.out.println("Return attempt 1: " + (b1.returnBook() ? "success" : "failed, already returned"));
        System.out.println("Borrow attempt 3: " + (b1.borrow() ? "success" : "failed, already borrowed"));

        b1.printDetails();
        b2.printDetails();
        b3.printDetails();
    }
}
