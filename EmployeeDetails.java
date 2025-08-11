public class EmployeeDetails {
    private String name;
    private int id;
    private double salary;

    // Constructor
    public EmployeeDetails(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    // Method to display employee details
    public void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + id);
        System.out.println("Salary: ₹" + salary);
    }

    // Main method
    public static void main(String[] args) {
        EmployeeDetails emp1 = new EmployeeDetails("John Doe", 101, 55000.00);
        emp1.displayDetails();
    }
}
