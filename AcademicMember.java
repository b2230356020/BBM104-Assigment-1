public class AcademicMember extends User {
    private String department;
    private String faculty;
    private String title;

    public AcademicMember(String ID, String name, String phone_number, String department, String faculty, String title) {
        super(ID, name, phone_number);
        this.department = department;
        this.faculty = faculty;
        this.title = title;
    }

    // Returns the maximum number of items an academic member can borrow
    @Override
    public int getMaxItems() {
        return 3;
    }

    // Returns a formatted string with the academic member's information
    @Override
    public String getDisplayInfo() {
        return "------ User Information for " + ID + " ------\n" +
                "Name: " + title + " " + name + " Phone: " + phone_number + "\n" +
                "Faculty: " + faculty + " Department: " + department + "\n";
    }
}