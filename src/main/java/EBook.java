public class EBook extends Book {
    private double fileSizeMB;
    private String format;

    public EBook(String title, String author, String isbn, int pages, double fileSizeMB, String format) {
        super(title, author, isbn, pages);
        this.fileSizeMB = fileSizeMB;
        this.format = format;
    }

    public String getFormat() {
        return format;
    }

    @Override
    public int getLoanPeriodDays() {
        return 7;
    }

    @Override
    public String toString() {
        return super.toString() + ", Format: " + this.getFormat() + ", " + "File Size: " + this.fileSizeMB;
    }
}
