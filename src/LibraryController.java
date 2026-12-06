import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class LibraryController {
    private final LibraryCatalog catalog;
    private final Librarian librarian;
    private final Map<String, LibraryMember> members = new LinkedHashMap<>();
    // Demonstration policy: $0.50 for every overdue day; not UTD's real policy.
    private static final BigDecimal DAILY_LATE_FEE = new BigDecimal("0.50");

    public LibraryController(LibraryCatalog catalog, Librarian librarian) {
        this.catalog = catalog;
        this.librarian = librarian;
    }
    public void registerMember(LibraryMember member) { members.put(member.getUtdID(), member); }
    public LibraryMember getMember(String utdID) { return members.get(utdID); }
    public Collection<LibraryMember> getMembers() { return members.values(); }
    public List<LibraryItem> searchCatalog(String criteria) { return catalog.searchCatalog(criteria); }

    public Borrowing borrowItem(String utdID, String itemID) {
        LibraryMember member = requireMember(utdID);
        if (!member.canBorrow()) throw new IllegalStateException("Member is not eligible to borrow.");
        if (catalog.findItem(itemID) == null) throw new IllegalArgumentException("Item not found.");
        ItemCopy copy = catalog.findAvailableCopy(itemID);
        if (copy == null) throw new IllegalStateException("Item is unavailable. You can reserve it.");
        if (!requestCheckoutConfirmation(copy.getCopyID())) {
            throw new IllegalStateException("Librarian did not confirm checkout.");
        }
        Borrowing borrowing = member.recordBorrowing(copy);
        copy.markBorrowed();
        return borrowing;
    }

    public void returnItem(String utdID, String copyID) {
        returnItemOnDate(utdID, copyID, LocalDate.now());
    }

    // Package-private date override makes the overdue case easy to test.
    void returnItemOnDate(String utdID, String copyID, LocalDate date) {
        LibraryMember member = requireMember(utdID);
        Borrowing borrowing = member.getActiveBorrowing(copyID);
        if (borrowing == null) throw new IllegalStateException("No active borrowing for that copy.");
        if (!requestReturnConfirmation(copyID)) {
            throw new IllegalStateException("Librarian did not confirm return.");
        }
        borrowing.recordReturn(date);
        if (borrowing.isOverdue(date)) {
            long overdueDays = ChronoUnit.DAYS.between(borrowing.getDueDate(), date);
            member.addFee(new Fee(borrowing, DAILY_LATE_FEE.multiply(BigDecimal.valueOf(overdueDays))));
        }
        LibraryItem item = borrowing.getCopy().getItem();
        Reservation next = item.getNextReservation();
        if (next != null) {
            next.markReady();
            borrowing.getCopy().setStatus(ItemCopy.RESERVED);
        } else {
            borrowing.getCopy().setStatus(ItemCopy.AVAILABLE);
        }
    }

    public Reservation reserveItem(String utdID, String itemID) {
        LibraryMember member = requireMember(utdID);
        if (!member.canReserve()) throw new IllegalStateException("Member is not eligible to reserve.");
        LibraryItem item = catalog.findItem(itemID);
        if (item == null) throw new IllegalArgumentException("Item not found.");
        if (item.hasAvailableCopy()) throw new IllegalStateException("Item is available. Borrow it instead.");
        if (item.hasActiveReservation(utdID)) {
            throw new IllegalStateException("You already have an active reservation for this item.");
        }
        Reservation reservation = member.createReservation(item, LocalDate.now());
        item.addReservation(reservation);
        return reservation;
    }

    public boolean requestCheckoutConfirmation(String copyID) { return librarian.confirmCheckout(copyID); }
    public boolean requestReturnConfirmation(String copyID) { return librarian.confirmReturn(copyID); }
    private LibraryMember requireMember(String utdID) {
        LibraryMember member = members.get(utdID);
        if (member == null) throw new IllegalArgumentException("Unknown UTD ID.");
        return member;
    }
}
