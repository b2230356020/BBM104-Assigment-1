public class DVD extends LibraryItem {
    private String director;
    private String category;
    private String runtime;

    public DVD(String ID, String title, String director, String category, String runtime, String type) {
        super(ID, title, type);
        this.director = director;
        this.category = category;
        this.runtime = runtime;
    }

    // Provides detailed information about the DVD
    @Override
    public String getItemInfo() {

        // Determine the DVD's availability status
        String status = isBorrowed ? "Borrowed" : "Available";

        // Create the basic information string for the DVD
        String info = "------ Item Information for " + ID + " ------\n" +
                "ID: " + ID + " Name: " + title + " Status: " + status;

        // If the DVD is borrowed, append the borrow details
        if (isBorrowed && borrowRecord != null) {
            info += " Borrowed Date: " + borrowRecord.borrowDate + " Borrowed by: " + borrowRecord.userName;
        }

        // Append the director, category, and runtime of the DVD
        info += "\nDirector: " + director + " Category: " + category + " Runtime: " + runtime + "\n";

        return info;
    }
}