import java.math.BigDecimal;

public class Fee {
    private final Borrowing borrowing;
    private final BigDecimal amount;
    private boolean paid;

    public Fee(Borrowing borrowing, BigDecimal amount) {
        this.borrowing = borrowing;
        this.amount = amount;
    }
    public Borrowing getBorrowing() { return borrowing; }
    public BigDecimal getAmount() { return amount; }
    public boolean isPaid() { return paid; }
    public void markPaid() { paid = true; }
}
