import java.time.LocalDate;

public class BorrowingFactory {
    public Borrowing createBorrowing(LibraryMember member, ItemCopy copy, int loanPeriodDays) {
        if (loanPeriodDays <= 0) throw new IllegalArgumentException("Loan period must be positive.");
        LocalDate today = LocalDate.now();
        return new Borrowing(member, copy, today, today.plusDays(loanPeriodDays));
    }
}
