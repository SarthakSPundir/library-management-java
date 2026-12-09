public class ItemNotAvailableException extends RuntimeException {
    public ItemNotAvailableException(String id) {
        super("Library item is not available: " + id);
    }
}
