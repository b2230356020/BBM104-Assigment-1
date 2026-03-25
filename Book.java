public class Book extends LibraryItem {
    private String author;
    private String category;

    public Book(String ID, String title, String author, String category, String type) {
        super(ID, title, type);
        this.author = author;
        this.category = category;
    }

    // Provides detailed information about the book
    @Override
    public String getItemInfo() {

        // Determine the book's availability status
        String status = isBorrowed ? "Borrowed" : "Available";

        // Create the basic information string for the book
        String info = "------ Item Information for " + ID + " ------\n" +
                "ID: " + ID + " Name: " + title + " Status: " + status;

        // If the book is borrowed, append the borrow details
        if (isBorrowed && borrowRecord != null) {
            info += " Borrowed Date: " + borrowRecord.borrowDate + " Borrowed by: " + borrowRecord.userName;
        }

        // Append the author and category of the book
        info += "\nAuthor: " + author + " Genre: " + category + "\n";

        return info;
    }
}