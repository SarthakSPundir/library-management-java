public class Book extends LibraryItem implements Renewable {
    private String author;
    private int pages;
    private int renewCount = 0;
    private static final int MAX_RENEWALS = 2;

    public Book(String title, String author, String isbn, int pages) {
        super(isbn, title);
        this.author = author;
        setPages(pages);
    }

    public Book(String title, String author) {
        this(title, author, "UNKNOWN", 0);
    }

    public String getAuthor() {
        return this.author;
    }

    public int getPages() {
        return this.pages;
    }

    public String getIsbn() {
        return this.getId();
    }

    public void setPages(int pages) {
        if (pages < 0) {
            throw new IllegalArgumentException("pages cannot be negative");
        }
        this.pages = pages;
    }

    @Override
    public int getLoanPeriodDays() {
        return 14;
    }

    @Override
    public boolean renew() {
        if (renewCount >= MAX_RENEWALS) {
            return false;
        }
        renewCount++;
        return true;
    }

    @Override
    public String toString() {
        return super.toString() + "Book is written by: " + this.getAuthor() + " and has " + this.getPages() + " pages.";
    }
}