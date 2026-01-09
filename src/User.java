import java.time.LocalDate;

public class User {
    // Step 2: Fields
    protected String name;
    protected LocalDate dob;

    // Default Constructor
    public User() {
        this.name = null;
        this.dob = LocalDate.now();
    }

    // Constructor with parameters
    public User(String name, int year, int month, int day) {
        this.name = name;
        this.dob = LocalDate.of(year, month, day);
    }

    // Encapsulation (Getters and Setters)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    // Method to display information
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Birthday: " + dob);
    } }
