// This class serves as a base for different types of items in the library (e.g., books, magazines, DVDs)
public abstract class LibraryItem {
    protected String ID;
    protected String title;
    protected String type; // normal, reference, rare, limited
    protected boolean isBorrowed = false;
    protected BorrowRecord borrowRecord = null;

    public LibraryItem(String ID, String title, String type) {
        this.ID = ID;
        this.title = title;
        this.type = type;
    }
    // Returns whether the item is available for borrowing (not borrowed)
    public boolean isAvailable() {
        return !isBorrowed;
    }
    // Method to borrow the item and set the borrow record
    public void borrowItem(BorrowRecord br) {
        isBorrowed = true;
        borrowRecord = br;
    }
    // Method to return the item and clear the borrow record
    public void returnItem() {
        isBorrowed = false;
        borrowRecord = null;
    }
    //Gets information about the library item
    public abstract String getItemInfo();
}