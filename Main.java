public class Main {
    public static void main(String[] args) {
        // ------------------------------
        // 1. Instance vs Class Variables
        // ------------------------------

        System.out.println("=== Problem 1: Product Inventory ===");
        Product p1 = new Product("Laptop", 55000);
        Product p2 = new Product("Mobile", 20000);
        p1.displayProductDetails();
        p2.displayProductDetails();
        Product.displayTotalProducts();

        System.out.println("\n=== Problem 2: Online Course Management ===");
        Course c1 = new Course("Java Programming", 6, 15000);
        Course c2 = new Course("Python Development", 4, 12000);
        c1.displayCourseDetails();
        c2.displayCourseDetails();
        Course.updateInstituteName("Tech Academy");
        c1.displayCourseDetails(); // after update

        System.out.println("\n=== Problem 3: Vehicle Registration ===");
        Vehicle v1 = new Vehicle("Himanshu", "Car");
        Vehicle v2 = new Vehicle("Richa", "Bike");
        v1.displayVehicleDetails();
        v2.displayVehicleDetails();
        Vehicle.updateRegistrationFee(6000);
        v1.displayVehicleDetails(); // after update

        // ------------------------------
        // 2. Access Modifiers
        // ------------------------------

        System.out.println("\n=== Problem 1: University Management System ===");
        PostgraduateStudent pg = new PostgraduateStudent(101, "Ankit", 8.5, "Computer Science");
        pg.displayDetails();
        pg.setCGPA(9.0); // modify private using public method
        System.out.println("Updated CGPA: " + pg.getCGPA());

        System.out.println("\n=== Problem 2: Book Library System ===");
        EBook eb = new EBook("ISBN12345", "OOP in Java", "John Doe", "PDF");
        eb.displayDetails();
        eb.setAuthor("Jane Smith");
        System.out.println("Updated Author: " + eb.getAuthor());

        System.out.println("\n=== Problem 3: Bank Account Management ===");
        SavingsAccount sa = new SavingsAccount(98765, "Rahul Sharma", 10000, 5.5);
        sa.displayDetails();
        sa.deposit(5000);
        sa.withdraw(3000);
        System.out.println("Balance after transactions: " + sa.getBalance());

        System.out.println("\n=== Problem 4: Employee Records ===");
        Manager mgr = new Manager(1001, "IT", 75000, "Project Manager");
        mgr.displayDetails();
        mgr.setSalary(80000); // modifying private salary using public method
        System.out.println("Updated Salary: " + mgr.getSalary());
    }
}

// ------------------------------
// Problem 1: Product Inventory
// ------------------------------
class Product {
    String productName;
    double price;
    static int totalProducts = 0;

    Product(String productName, double price) {
        this.productName = productName;
        this.price = price;
        totalProducts++;
    }

    void displayProductDetails() {
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
    }

    static void displayTotalProducts() {
        System.out.println("Total Products: " + totalProducts);
    }
}

// ------------------------------
// Problem 2: Online Course Management
// ------------------------------
class Course {
    String courseName;
    int duration;
    double fee;
    static String instituteName = "Default Institute";

    Course(String courseName, int duration, double fee) {
        this.courseName = courseName;
        this.duration = duration;
        this.fee = fee;
    }

    void displayCourseDetails() {
        System.out.println("Course Name: " + courseName);
        System.out.println("Duration: " + duration + " months");
        System.out.println("Fee: " + fee);
        System.out.println("Institute: " + instituteName);
    }

    static void updateInstituteName(String newName) {
        instituteName = newName;
    }
}

// ------------------------------
// Problem 3: Vehicle Registration
// ------------------------------
class Vehicle {
    String ownerName;
    String vehicleType;
    static double registrationFee = 5000;

    Vehicle(String ownerName, String vehicleType) {
        this.ownerName = ownerName;
        this.vehicleType = vehicleType;
    }

    void displayVehicleDetails() {
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Registration Fee: " + registrationFee);
    }

    static void updateRegistrationFee(double newFee) {
        registrationFee = newFee;
    }
}

// ------------------------------
// Problem 1: University Management
// ------------------------------
class Student {
    public int rollNumber;
    protected String name;
    private double CGPA;

    Student(int rollNumber, String name, double CGPA) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.CGPA = CGPA;
    }

    public double getCGPA() {
        return CGPA;
    }

    public void setCGPA(double CGPA) {
        this.CGPA = CGPA;
    }
}

class PostgraduateStudent extends Student {
    String specialization;

    PostgraduateStudent(int rollNumber, String name, double CGPA, String specialization) {
        super(rollNumber, name, CGPA);
        this.specialization = specialization;
    }

    void displayDetails() {
        System.out.println("Roll No: " + rollNumber);
        System.out.println("Name: " + name); 
        System.out.println("CGPA: " + getCGPA());
        System.out.println("Specialization: " + specialization);
    }
}

// ------------------------------
// Problem 2: Book Library System
// ------------------------------
class Book {
    public String ISBN;
    protected String title;
    private String author;

    Book(String ISBN, String title, String author) {
        this.ISBN = ISBN;
        this.title = title;
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
}

class EBook extends Book {
    String format;

    EBook(String ISBN, String title, String author, String format) {
        super(ISBN, title, author);
        this.format = format;
    }

    void displayDetails() {
        System.out.println("ISBN: " + ISBN);
        System.out.println("Title: " + title);
        System.out.println("Author: " + getAuthor());
        System.out.println("Format: " + format);
    }
}

// ------------------------------
// Problem 3: Bank Account Management
// ------------------------------
class BankAccount {
    public int accountNumber;
    protected String accountHolder;
    private double balance;

    BankAccount(int accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }
    public void deposit(double amount) {
        balance += amount;
    }
    public void withdraw(double amount) {
        if (balance >= amount)
            balance -= amount;
        else
            System.out.println("Insufficient Balance!");
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;

    SavingsAccount(int accountNumber, String accountHolder, double balance, double interestRate) {
        super(accountNumber, accountHolder, balance);
        this.interestRate = interestRate;
    }

    void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + getBalance());
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}

// ------------------------------
// Problem 4: Employee Records
// ------------------------------
class Employee {
    public int employeeID;
    protected String department;
    private double salary;

    Employee(int employeeID, String department, double salary) {
        this.employeeID = employeeID;
        this.department = department;
        this.salary = salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
    public double getSalary() {
        return salary;
    }
}

class Manager extends Employee {
    String role;

    Manager(int employeeID, String department, double salary, String role) {
        super(employeeID, department, salary);
        this.role = role;
    }

    void displayDetails() {
        System.out.println("Employee ID: " + employeeID);
        System.out.println("Department: " + department);
        System.out.println("Salary: " + getSalary());
        System.out.println("Role: " + role);
    }
}
