import java.util.List;
import java.util.Scanner;

public class LibraryUserInterface {
    private final LibraryController controller;
    private final Scanner scanner = new Scanner(System.in);

    public LibraryUserInterface(LibraryController controller) { this.controller = controller; }
    public void showMenu() {
        System.out.println("\n=== CS4376 Library Management System (Java Demo) ===");
        System.out.println("1. Search catalog");
        System.out.println("2. Borrow item");
        System.out.println("3. Return item");
        System.out.println("4. Reserve unavailable item");
        System.out.println("5. View member's borrowing and reservations");
        System.out.println("0. Exit");
        System.out.print("Choice: ");
    }
    public void displayResult(String message) { System.out.println(message); }

    public void run() {
        displayResult("Demo accounts: UTD1 (Alice), UTD2 (Bob)");
        displayResult("Demo items: BOOK1 (Hunger Games; BOOK-1 available), BOOK2 (Operating System Concepts; BOOK-2 borrowed by UTD2)");
        while (true) {
            showMenu();
            String choice = scanner.nextLine().trim();
            if (choice.equals("0")) { displayResult("Goodbye!"); return; }
            try {
                switch (choice) {
                    case "1": search(); break;
                    case "2": selectBorrowItem(); break;
                    case "3": selectReturn(); break;
                    case "4": selectReserveItem(); break;
                    case "5": showMemberRecords(); break;
                    default: displayResult("Choose 0-5.");
                }
            } catch (IllegalArgumentException | IllegalStateException ex) {
                displayResult("Error: " + ex.getMessage());
            }
        }
    }
    private String ask(String label) { System.out.print(label); return scanner.nextLine().trim(); }
    private String askMemberID() { return ask("UTD ID (UTD1 or UTD2): "); }
    private void search() {
        List<LibraryItem> found = controller.searchCatalog(ask("Search title/author/ID: "));
        if (found.isEmpty()) { displayResult("No results found."); return; }
        for (LibraryItem item : found) {
            displayResult(item.getItemID() + " - " + item.getTitle() + " by " + item.getAuthor()
                    + " | available: " + item.hasAvailableCopy());
            for (ItemCopy copy : item.getCopies()) {
                displayResult("   copy " + copy.getCopyID() + ": " + copy.getStatus());
            }
        }
    }
    public void selectBorrowItem() {
        String utdID = askMemberID();
        String itemID = ask("Item ID: ");
        Borrowing borrowing = controller.borrowItem(utdID, itemID);
        displayResult("Borrowed copy " + borrowing.getCopy().getCopyID() + ". Due " + borrowing.getDueDate());
    }
    public void selectReturn() {
        String utdID = askMemberID();
        String copyID = ask("Copy ID (e.g., BOOK-1): ");
        LibraryMember member = controller.getMember(utdID);
        int feesBefore = member == null ? 0 : member.getFees().size();
        controller.returnItem(utdID, copyID);
        displayResult("Returned copy " + copyID + ".");
        if (member.getFees().size() > feesBefore) {
            displayResult("Demo late fee: $" + member.getFees().get(member.getFees().size()-1).getAmount());
        }
    }
    public void selectReserveItem() {
        String utdID = askMemberID();
        String itemID = ask("Unavailable item ID: ");
        Reservation reservation = controller.reserveItem(utdID, itemID);
        displayResult("Reservation " + reservation.getReservationID() + " confirmed for "
                + reservation.getItem().getTitle());
    }
    private void showMemberRecords() {
        LibraryMember member = controller.getMember(askMemberID());
        if (member == null) { displayResult("Unknown UTD ID."); return; }
        displayResult("Borrowing history for " + member.getName() + ":");
        for (Borrowing borrowing : member.getBorrowings()) {
            displayResult("  " + borrowing.getCopy().getCopyID() + " " + borrowing.getStatus()
                    + " (due " + borrowing.getDueDate() + ")");
        }
        displayResult("Reservations:");
        for (Reservation reservation : member.getReservations()) {
            displayResult("  " + reservation.getReservationID() + ": "
                    + reservation.getItem().getTitle() + " " + reservation.getStatus());
        }
    }
}
