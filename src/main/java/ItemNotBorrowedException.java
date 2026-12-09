public class ItemNotBorrowedException extends RuntimeException {
    public ItemNotBorrowedException(String id) {
        super("Library Item is not borrowed: " + id);
    }
}
