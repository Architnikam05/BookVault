public class Book {

    // Data Members
    private int bookId;
    private String bookName;
    private String authorName;
    private boolean isIssued;

    // Constructor
    public Book(int bookId, String bookName, String authorName) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.authorName = authorName;
        this.isIssued = false;
    }

    // Getters
    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public String getAuthorName() {
        return authorName;
    }

    public boolean isIssued() {
        return isIssued;
    }

    // Setter
    public void setIssued(boolean issued) {
        this.isIssued = issued;
    }

    // Display Book Details
    public void displayBook() {
        System.out.println("----------------------------------------");
        System.out.println("Book ID      : " + bookId);
        System.out.println("Book Name    : " + bookName);
        System.out.println("Author Name  : " + authorName);
        System.out.println("Status       : " + (isIssued ? "Issued" : "Available"));
    }
}
