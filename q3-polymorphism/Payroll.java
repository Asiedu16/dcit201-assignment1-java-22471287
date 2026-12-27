// Justina Asiedu

// 22471287

// q3-polymorphism

public class Payroll {

    // a) Calculate total payroll
    public static double totalPayroll(Employee[] staff) {

        double total = 0;

        for (Employee employee : staff) {
            total += employee.calculatePay();
        }

        return total;
    }

    // b) Calculate default bonus of 10%
    public static double calculateBonus(Employee e) {

        return calculateBonus(e, 10);
    }

    // Overloaded method with custom percentage
    public static double calculateBonus(Employee e, double percent) {

        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {

        if (e instanceof HourlyEmployee) {

            HourlyEmployee hourly = (HourlyEmployee) e;

            return hourly.getName()
                    + " worked "
                    + hourly.getHoursWorked()
                    + " hours.";

        } else if (e instanceof CommissionEmployee) {

            CommissionEmployee commission = (CommissionEmployee) e;

            return commission.getName()
                    + " made sales of GHS "
                    + String.format("%.2f", commission.getSalesTotal());

        } else {

            return e.getName()
                    + " is on a fixed amount of GHS "
                    + String.format("%.2f", e.calculatePay());
        }
    }
}