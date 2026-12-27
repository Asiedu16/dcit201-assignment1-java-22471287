// Justina Asiedu

// 22471287

// q3-polymorphism

public class PayrollTest {

    public static void main(String[] args) {

        // Create employees
        Employee emp1 = new Employee(
                "Naomi Lamptey", "EMP001", 5000
        );

        Employee emp2 = new HourlyEmployee(
                "Richlove Gyamfi", "EMP002", 25, 180
        );

        Employee emp3 = new CommissionEmployee(
                "Nathaniel Asiedu", "EMP003", 2000, 10000, 0.05
        );

        Employee emp4 = new Intern(
                "Desmond Boakye", "EMP004"
        );

        // Store employees in one array
        Employee[] staff = {
                emp1, emp2, emp3, emp4
        };

        // Display employee details
        System.out.println("========== EMPLOYEE PAYROLL ==========");

        for (Employee employee : staff) {

            System.out.println(employee);

            System.out.println("Description: "
                    + Payroll.describe(employee));

            System.out.printf("10%% Bonus: GHS %.2f%n",
                    Payroll.calculateBonus(employee));

            System.out.println("--------------------------------------");
        }

        // Test overloaded bonus method
        System.out.println("\nCustom 15% Bonus for Naomi: GHS "
                + String.format("%.2f",
                Payroll.calculateBonus(emp1, 15)));

        // Display total payroll
        System.out.println("\nTOTAL PAYROLL: GHS "
                + String.format("%.2f",
                Payroll.totalPayroll(staff)));

        System.out.println("\n========== PAYROLL COMPLETED ==========");
    }
}