// BorrowRecord class represents a record of an item borrowed from the library
// It stores information about the item, the borrow date, and the user who borrowed it
public class BorrowRecord {
    public LibraryItem item;
    public String borrowDate;  // format: dd/MM/yyyy
    public String userID;
    public String userName;

    public BorrowRecord(LibraryItem item, String borrowDate, String userID, String userName) {
        this.item = item;
        this.borrowDate = borrowDate;
        this.userID = userID;
        this.userName = userName;
    }
}