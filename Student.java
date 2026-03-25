public class Student extends User {
    private String department;
    private String faculty;
    private String grade;

    public Student(String ID, String name, String phone_number, String department, String faculty, String grade) {
        super(ID, name, phone_number);
        this.department = department;
        this.faculty = faculty;
        this.grade = grade;
    }

    // Returns the maximum number of items a student can borrow
    @Override
    public int getMaxItems() {
        return 5;
    }

    // Returns a formatted string with the student's information
    @Override
    public String getDisplayInfo() {
        return "------ User Information for " + ID + " ------\n" +
                "Name: " + name + " Phone: " + phone_number + "\n" +
                "Faculty: " + faculty + " Department: " + department + " Grade: " + grade + "th\n";
    }
}