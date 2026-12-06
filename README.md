# Library Management System — CS 4376 Final Project

This is a partial Java implementation of our Library Management System design for CS 4376. It is a console program that demonstrates how the classes in our UML diagrams work together.

## Three core use cases implemented

- **Borrow Item:** A member borrows an available book. The system records the loan and due date and marks the copy as borrowed.
- **Return Item:** A member returns a borrowed copy. The system records the return and updates availability. It also handles a waiting reservation or a late fee when applicable.
- **Reserve Item:** A member reserves a book when no copies are available. The system prevents duplicate reservations.

The menu also lets users search books and view their borrowing and reservation records.

## Demo accounts and books

| UTD ID | Member |
|---|---|
| `UTD1` | Alice |
| `UTD2` | Bob |

| Item ID | Book | Copy ID | Starting status |
|---|---|---|---|
| `BOOK1` | Hunger Games | `BOOK-1` | Available |
| `BOOK2` | Operating System Concepts | `BOOK-2` | Borrowed by Bob (`UTD2`) |

An **item ID** identifies the book title; a **copy ID** identifies its physical copy.

## How to run

1. Clone this repository and open the project folder in VS Code.
2. Open a new terminal in VS Code.
3. Compile the Java files:
    ```powershell
    javac -d out (Get-ChildItem .\src\*.java).FullName
    ```

4. Run the program:
    ```powershell
    java -cp out Main
    ```

5. Choose an option from the console menu to use the library system.

To run the included tests, open a PowerShell terminal in the project folder and enter:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out (Get-ChildItem .\src\*.java).FullName
java -cp out DemoTests
```

## Quick demonstration

1. **Borrow:** Choose `2`, enter `UTD1`, then `BOOK1`. Alice borrows copy `BOOK-1`.
2. **Return:** Choose `3`, enter `UTD1`, then `BOOK-1`. That copy becomes available again.
3. **Reserve:** Choose `4`, enter `UTD1`, then `BOOK2`. Alice reserves the book currently borrowed by Bob.
4. **Optional:** Choose `3`, enter `UTD2` and `BOOK-2`. Then choose `5` with `UTD1` to see Alice's reservation marked `READY`.

## How the code follows our design

- `LibraryController` coordinates the requests.
- `LibraryMember` manages a member's loans and reservations.
- `BorrowingFactory` creates `Borrowing` objects.
- `LibraryItem` and `ItemCopy` track books, copies, and availability.
- `Librarian` provides simulated checkout and return confirmations.

This is a **member-facing demonstration**, not the complete library system. UTD accounts and librarian confirmation are simulated; there is no real login or database. All data is stored in memory and **resets when the program restarts**. Demo loans last 14 days, and sample late fees are $0.50 per overdue day; these are not official UTD policies.
