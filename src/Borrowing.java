import java.time.LocalDate;

public class Borrowing {
    private final LibraryMember member;
    private final ItemCopy copy;
    private final LocalDate borrowDate;
    private final LocalDate dueDate;
    private LocalDate returnDate;
    private String status = "ACTIVE";

    public Borrowing(LibraryMember member, ItemCopy copy, LocalDate borrowDate, LocalDate dueDate) {
        this.member = member;
        this.copy = copy;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }
    public LibraryMember getMember() { return member; }
    public ItemCopy getCopy() { return copy; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public String getStatus() { return status; }
    public boolean isActive() { return "ACTIVE".equals(status); }
    public boolean isOverdue(LocalDate date) { return date.isAfter(dueDate); }
    public void recordReturn(LocalDate date) {
        if (!isActive()) throw new IllegalStateException("This item was already returned.");
        returnDate = date;
        status = "RETURNED";
    }
}
