import java.util.ArrayList;
import java.util.List;

// Abstract class representing a generic user in the system
public abstract class User {
    protected String ID;
    protected String name;
    protected String phone_number;
    protected double penalty = 0;
    // List to keep track of items the user has borrowed
    protected List<BorrowRecord> borrowedItems = new ArrayList<>();

    public User(String ID, String name, String phone_number) {
        this.ID = ID;
        this.name = name;
        this.phone_number = phone_number;
    }

    // the maximum number of items a user can borrow
    public abstract int getMaxItems();

    // Returns the list of borrowed items
    public List<BorrowRecord> getBorrowedItems() {
        return borrowedItems;
    }

    // Returns the current penalty amount
    public double getPenalty() {
        return penalty;
    }

    // Adds a new borrowed item to the user's list
    public void addBorrowedItem(BorrowRecord br) {
        borrowedItems.add(br);
    }

    // Gets user display information
    public abstract String getDisplayInfo();
}