public class UTDAccount {
    private final String utdID;
    private final String libraryRole;
    private boolean active;

    public UTDAccount(String utdID, String libraryRole) {
        this.utdID = utdID;
        this.libraryRole = libraryRole;
        this.active = true;
    }

    public String getUtdID() { return utdID; }
    public String getLibraryRole() { return libraryRole; }
    public boolean isActive() { return active; }
    public boolean hasRole(String role) {
        return active && libraryRole.equalsIgnoreCase(role);
    }
    public void setActive(boolean active) { this.active = active; }
}
