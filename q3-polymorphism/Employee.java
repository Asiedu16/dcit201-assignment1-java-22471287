// Justina Asiedu

// 22471287

// q3-polymorphism

public class Employee {

    // Private instance variables
    private String name;
    private String staffId;
    private double monthlySalary;

    // Constructor
    public Employee(String name, String staffId, double monthlySalary) {
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Getter for staff ID
    public String getStaffId() {
        return staffId;
    }

    // Calculate monthly pay
    public double calculatePay() {
        return monthlySalary;
    }

    // Return employee role
    public String getRole() {
        return "Salaried";
    }

    // Override toString()
    @Override
    public String toString() {
        return "Staff ID: " + getStaffId()
                + " | Name: " + getName()
                + " | Role: " + getRole()
                + " | Pay: GHS " + String.format("%.2f", calculatePay());
    }

}