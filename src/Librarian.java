public class Librarian {
    private final String staffID;
    private final UTDAccount account;

    public Librarian(String staffID, UTDAccount account) {
        this.staffID = staffID;
        this.account = account;
    }

    public String getStaffID() { return staffID; }

    // For the class demonstration, the registered librarian authorizes transactions.
    // There is no connection to the real UTD authentication portal.
    public boolean confirmCheckout(String copyID) {
        return account.isActive() && account.hasRole("LIBRARIAN") && copyID != null;
    }

    public boolean confirmReturn(String copyID) {
        return account.isActive() && account.hasRole("LIBRARIAN") && copyID != null;
    }
}
