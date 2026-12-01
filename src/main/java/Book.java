public class Book {
    String title;
    String author;
    String isbn;
    int pages;
    boolean available;
    public Book(String title, String author, String isbn, int pages) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.pages = pages;
        this.available = true;
    }
    public Book(String  title, String author) {
        this(title,author,"UNKNOWN",0);
    }
    boolean borrow(){
        if(available){
            available = false;
            return true;
        }
        return false;
    }
    boolean returnBook(){
        if(available){
            return false;
        }
        available = true;
        return true;
    }
    void printDetails(){
        System.out.println("Title: " + this.title + " by " + this.author + " isbn: " + this.isbn + " ( " + this.pages + " pages )");
    }
}
