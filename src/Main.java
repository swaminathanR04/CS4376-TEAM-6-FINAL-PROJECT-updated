public class Main {
    public static LibraryController makeDemoController() {
        LibraryCatalog catalog = new LibraryCatalog();
        LibraryItem hungerGames = new LibraryItem("BOOK1", "Hunger Games", "Suzanne Collins");
        hungerGames.addCopy("BOOK-1");
        catalog.addItem(hungerGames);

        LibraryItem operatingSystems = new LibraryItem("BOOK2", "Operating System Concepts", "Silberschatz et al.");
        operatingSystems.addCopy("BOOK-2");
        catalog.addItem(operatingSystems);

        Librarian librarian = new Librarian("STAFF01", new UTDAccount("STAFF01", "LIBRARIAN"));
        LibraryController controller = new LibraryController(catalog, librarian);
        controller.registerMember(new LibraryMember(new UTDAccount("UTD1", "MEMBER"), "Alice"));
        controller.registerMember(new LibraryMember(new UTDAccount("UTD2", "MEMBER"), "Bob"));

        // Pre-borrow BOOK2 so it can be used to demonstrate a reservation.
        controller.borrowItem("UTD2", "BOOK2");
        return controller;
    }
    public static void main(String[] args) {
        new LibraryUserInterface(makeDemoController()).run();
    }
}
