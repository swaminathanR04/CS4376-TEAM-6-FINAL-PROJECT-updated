import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LibraryItem {
    private final String itemID;
    private final String title;
    private final String author;
    private final List<ItemCopy> copies = new ArrayList<>();
    private final List<Reservation> reservations = new ArrayList<>();

    public LibraryItem(String itemID, String title, String author) {
        this.itemID = itemID;
        this.title = title;
        this.author = author;
    }

    public String getItemID() { return itemID; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public List<ItemCopy> getCopies() { return Collections.unmodifiableList(copies); }
    public List<Reservation> getReservations() { return Collections.unmodifiableList(reservations); }

    public void addCopy(String copyID) { copies.add(new ItemCopy(copyID, this)); }
    public boolean hasAvailableCopy() {
        for (ItemCopy copy : copies) if (copy.isAvailable()) return true;
        return false;
    }
    public boolean hasActiveReservation(String utdID) {
        for (Reservation reservation : reservations) {
            if (reservation.isActive() && reservation.getMember().getUtdID().equals(utdID)) return true;
        }
        return false;
    }
    public Reservation getNextReservation() {
        // Reservations are stored in insertion order (FIFO).
        for (Reservation reservation : reservations) {
            if (reservation.isWaiting()) return reservation;
        }
        return null;
    }
    public void addReservation(Reservation reservation) { reservations.add(reservation); }
}
