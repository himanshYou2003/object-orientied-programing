class Student {
    public int rollNumber;     // public
    protected String name;     // protected
    private double CGPA;       // private

    // Constructor
    Student(int rollNumber, String name, double CGPA) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.CGPA = CGPA;
    }

    // Public Methods to access CGPA
    public double getCGPA() {
        return CGPA;
    }

    public void setCGPA(double CGPA) {
        this.CGPA = CGPA;
    }
}

// Subclass
class PostgraduateStudent extends Student {
    String specialization;

    PostgraduateStudent(int rollNumber, String name, double CGPA, String specialization) {
        super(rollNumber, name, CGPA);
        this.specialization = specialization;
    }

    void displayDetails() {
        System.out.println("Roll No: " + rollNumber);
        System.out.println("Name: " + name); // can access protected
        System.out.println("CGPA: " + getCGPA()); // access via public method
        System.out.println("Specialization: " + specialization);
    }
}
