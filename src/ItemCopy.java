public class ItemCopy {
    public static final String AVAILABLE = "AVAILABLE";
    public static final String BORROWED = "BORROWED";
    public static final String RESERVED = "RESERVED";

    private final String copyID;
    private final LibraryItem item;
    private String status = AVAILABLE;

    public ItemCopy(String copyID, LibraryItem item) {
        this.copyID = copyID;
        this.item = item;
    }

    public String getCopyID() { return copyID; }
    public LibraryItem getItem() { return item; }
    public String getStatus() { return status; }
    public boolean isAvailable() { return AVAILABLE.equals(status); }
    public void markBorrowed() {
        if (!isAvailable()) throw new IllegalStateException("Copy is not available.");
        status = BORROWED;
    }
    public void setStatus(String status) {
        if (!AVAILABLE.equals(status) && !BORROWED.equals(status) && !RESERVED.equals(status)) {
            throw new IllegalArgumentException("Invalid copy status.");
        }
        this.status = status;
    }
}
