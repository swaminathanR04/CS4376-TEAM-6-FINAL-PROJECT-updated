import java.time.LocalDate;

public class DemoTests {
    private static int passed;
    private static void check(boolean condition, String name) {
        if (!condition) throw new AssertionError("FAILED: " + name);
        System.out.println("PASS: " + name);
        passed++;
    }
    private static void expectFailure(Runnable action, String name) {
        try {
            action.run();
        } catch (IllegalArgumentException | IllegalStateException expected) {
            check(true, name);
            return;
        }
        throw new AssertionError("FAILED: " + name + " (should have been rejected)");
    }
    public static void main(String[] args) {
        LibraryController controller = Main.makeDemoController();
        expectFailure(() -> controller.reserveItem("UTD1", "BOOK1"), "cannot reserve available item");
        Borrowing loan = controller.borrowItem("UTD1", "BOOK1");
        check(loan.isActive() && loan.getCopy().getStatus().equals(ItemCopy.BORROWED), "borrow marks copy borrowed");
        check(loan.getDueDate().equals(LocalDate.now().plusDays(14)), "factory assigns 14-day due date");
        Reservation reservation = controller.reserveItem("UTD1", "BOOK2");
        check(reservation.isActive(), "reserve unavailable item");
        expectFailure(() -> controller.reserveItem("UTD1", "BOOK2"), "cannot reserve same item twice");
        controller.returnItem("UTD2", "BOOK-2");
        check(reservation.getStatus().equals("READY"), "return makes next reservation ready");
        check(!loan.getCopy().getItem().getCopies().get(0).isAvailable(), "other loan still borrowed");
        controller.returnItem("UTD1", loan.getCopy().getCopyID());
        check(loan.getCopy().isAvailable() && loan.getStatus().equals("RETURNED"), "return restores availability");
        expectFailure(() -> controller.returnItem("UTD1", loan.getCopy().getCopyID()), "cannot return twice");
        Borrowing overdueLoan = controller.borrowItem("UTD1", "BOOK1");
        controller.returnItemOnDate("UTD1", overdueLoan.getCopy().getCopyID(), overdueLoan.getDueDate().plusDays(3));
        check(controller.getMember("UTD1").getFees().get(0).getAmount().toString().equals("1.50"),
                "overdue return creates 3-day demo fee");
        System.out.println("\nAll " + passed + " tests passed.");
    }
}
