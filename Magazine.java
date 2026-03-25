public class Magazine extends LibraryItem {
    private String publisher;
    private String category;

    public Magazine(String ID, String title, String publisher, String category, String type) {
        super(ID, title, type);
        this.publisher = publisher;
        this.category = category;
    }

    // Provides detailed information about the magazine
    @Override
    public String getItemInfo() {

        // Determine the magazine's availability status
        String status = isBorrowed ? "Borrowed" : "Available";

        // Create the basic information string for the magazine
        String info = "------ Item Information for " + ID + " ------\n" +
                "ID: " + ID + " Name: " + title + " Status: " + status;

        // If the magazine is borrowed, append the borrow details
        if (isBorrowed && borrowRecord != null) {
            info += " Borrowed Date: " + borrowRecord.borrowDate + " Borrowed by: " + borrowRecord.userName;
        }

        // Append the publisher and category (type) of the magazine
        info += "\nPublisher: " + publisher + " Category: " + category + "\n";

        return info;
    }
}