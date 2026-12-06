import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LibraryMember {
    private static final int DEMO_LOAN_PERIOD_DAYS = 14;
    private final UTDAccount account;
    private final String name;
    private final List<Borrowing> borrowings = new ArrayList<>();
    private final List<Reservation> reservations = new ArrayList<>();
    private final List<Fee> fees = new ArrayList<>();
    private final BorrowingFactory borrowingFactory = new BorrowingFactory();

    public LibraryMember(UTDAccount account, String name) {
        this.account = account;
        this.name = name;
    }
    public String getUtdID() { return account.getUtdID(); }
    public String getName() { return name; }
    public boolean canBorrow() { return account.hasRole("MEMBER"); }
    public boolean canReserve() { return account.hasRole("MEMBER"); }
    public List<Borrowing> getBorrowings() { return Collections.unmodifiableList(borrowings); }
    public List<Reservation> getReservations() { return Collections.unmodifiableList(reservations); }
    public List<Fee> getFees() { return Collections.unmodifiableList(fees); }
    public Borrowing getActiveBorrowing(String copyID) {
        for (Borrowing borrowing : borrowings) {
            if (borrowing.isActive() && borrowing.getCopy().getCopyID().equals(copyID)) return borrowing;
        }
        return null;
    }
    public Borrowing recordBorrowing(ItemCopy copy) {
        Borrowing borrowing = borrowingFactory.createBorrowing(this, copy, DEMO_LOAN_PERIOD_DAYS);
        borrowings.add(borrowing);
        return borrowing;
    }
    public Reservation createReservation(LibraryItem item, LocalDate date) {
        Reservation reservation = new Reservation(this, item, date);
        reservations.add(reservation);
        return reservation;
    }
    public void addFee(Fee fee) { fees.add(fee); }
}
