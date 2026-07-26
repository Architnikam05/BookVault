import java.util.ArrayList;

public class Library {

    // ArrayList to store Book Objects
    private ArrayList<Book> books;

    // Constructor
    public Library() {
        books = new ArrayList<>();
    }

    // Add Book
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully.");
    }

    // Display All Books
    public void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available in the library.");
            return;
        }

        System.out.println("\n========== LIBRARY BOOKS ==========");

        for (Book book : books) {
            book.displayBook();
        }

        System.out.println("----------------------------------------");
    }

    // Search Book by ID
    public Book searchBook(int bookId) {

        for (Book book : books) {

            if (book.getBookId() == bookId) {
                return book;
            }

        }

        return null;
    }

    // Issue Book
    public void issueBook(int bookId) {

        Book book = searchBook(bookId);

        if (book == null) {

            System.out.println("Book not found.");

        } else if (book.isIssued()) {

            System.out.println("Book is already issued.");

        } else {

            book.setIssued(true);
            System.out.println("Book issued successfully.");
        }
    }

    // Return Book
    public void returnBook(int bookId) {

        Book book = searchBook(bookId);

        if (book == null) {

            System.out.println("Book not found.");

        } else if (!book.isIssued()) {

            System.out.println("Book is already available.");

        } else {

            book.setIssued(false);
            System.out.println("Book returned successfully.");
        }
    }
}
