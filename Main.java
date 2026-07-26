public class Main {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("     BOOKVAULT MANAGEMENT SYSTEM");
        System.out.println("========================================");

        // Create Library Object
        Library library = new Library();

        // Create Book Objects
        Book b1 = new Book(101, "Java Programming", "James Gosling");
        Book b2 = new Book(102, "Python Basics", "Guido van Rossum");
        Book b3 = new Book(103, "Data Structures", "Mark Allen Weiss");

        // Add Books
        System.out.println("\nAdding Books...");
        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);

        // Display All Books
        System.out.println("\n===== ALL BOOKS =====");
        library.displayBooks();

        // Issue Book
        System.out.println("\n===== ISSUE BOOK =====");
        library.issueBook(102);

        // Display After Issue
        System.out.println("\n===== BOOKS AFTER ISSUE =====");
        library.displayBooks();

        // Return Book
        System.out.println("\n===== RETURN BOOK =====");
        library.returnBook(102);

        // Display After Return
        System.out.println("\n===== BOOKS AFTER RETURN =====");
        library.displayBooks();

        System.out.println("\n========================================");
        System.out.println("     THANK YOU FOR USING BOOKVAULT");
        System.out.println("========================================");
    }
}