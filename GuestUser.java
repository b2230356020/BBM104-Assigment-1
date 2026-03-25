public class GuestUser extends User {
    private String occupation;

    public GuestUser(String ID, String name, String phone_number, String occupation) {
        super(ID, name, phone_number);
        this.occupation = occupation;
    }

    // Returns the maximum number of items a guest user can borrow
    @Override
    public int getMaxItems() {
        return 1;
    }

    // Returns a formatted string with the guest user's information
    @Override
    public String getDisplayInfo() {
        return "------ User Information for " + ID + " ------\n" +
                "Name: " + name + " Phone: " + phone_number + "\n" +
                "Occupation: " + occupation + "\n";
    }
}
