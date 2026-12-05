import java.util.Objects;

public abstract class LibraryItem {
    private final String id;
    private final String title;
    private boolean available;
    private static int itemCount = 0;

    protected LibraryItem(String id, String title) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.title = title;
        this.available = true;
        itemCount++;
    }

    public String getId() {
        return this.id;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isAvailable() {
        return this.available;
    }

    public boolean borrow() {
        if (available) {
            available = false;
            return true;
        }
        return false;
    }

    public boolean returnBook() {
        if (available) {
            return false;
        }
        available = true;
        return true;
    }

    public abstract int getLoanPeriodDays();

    public static int getItemCount() {
        return itemCount;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "[id=" + getId() + ", title=" + getTitle() + "]";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LibraryItem other = (LibraryItem) o;
        return id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
