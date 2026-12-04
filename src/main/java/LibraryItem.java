public abstract class LibraryItem {
    private final String id;
    private final String title;
    private boolean available;

    protected LibraryItem(String id, String title){
        this.id = id;
        this.title = title;
        this.available = true;
    }
    public String getId(){
        return this.id;
    }
    public String getTitle(){
        return this.title;
    }
    public boolean isAvailable(){
        return this.available;
    }
    public boolean borrow(){
        if(available){
            available = false;
            return true;
        }
        return false;
    }
    public boolean returnBook(){
        if(available){
            return false;
        }
        available = true;
        return true;
    }
    public abstract int getLoanPeriodDays();

    @Override
    public String toString(){
        return getClass().getSimpleName() + "[id=" + getId() + ", title=" + getTitle() + "]";
    }
}
