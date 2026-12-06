public class ExtensionRequest {
    private final Borrowing borrowing;
    private String status = "PENDING";

    public ExtensionRequest(Borrowing borrowing) { this.borrowing = borrowing; }
    public Borrowing getBorrowing() { return borrowing; }
    public String getStatus() { return status; }
    public void approve() { status = "APPROVED"; }
    public void reject() { status = "REJECTED"; }
}
