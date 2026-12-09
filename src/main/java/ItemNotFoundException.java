public class ItemNotFoundException extends RuntimeException {
    public ItemNotFoundException(String id) {
        super("Library Item not found: " + id);
    }
}
