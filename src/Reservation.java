import java.time.LocalDate;
import java.util.concurrent.atomic.AtomicInteger;

public class Reservation {
    private static final AtomicInteger NEXT_ID = new AtomicInteger(1);
    private final String reservationID;
    private final LibraryMember member;
    private final LibraryItem item;
    private final LocalDate reservationDate;
    private String status = "ACTIVE";

    public Reservation(LibraryMember member, LibraryItem item, LocalDate reservationDate) {
        this.reservationID = "R" + NEXT_ID.getAndIncrement();
        this.member = member;
        this.item = item;
        this.reservationDate = reservationDate;
    }
    public String getReservationID() { return reservationID; }
    public LibraryMember getMember() { return member; }
    public LibraryItem getItem() { return item; }
    public LocalDate getReservationDate() { return reservationDate; }
    public String getStatus() { return status; }
    public boolean isActive() { return "ACTIVE".equals(status) || "READY".equals(status); }
    public boolean isWaiting() { return "ACTIVE".equals(status); }
    public void markReady() { status = "READY"; }
}
