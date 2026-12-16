// Name: Godwin Oppong | Student ID: 22463037 | Question 3
public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0.0;

        for (Employee employee : staff) {
            total += employee.calculatePay();
        }

        return total;
    }

    public static double calculateBonus(Employee employee) {
        // This version uses the default bonus rate of 10 percent.
        return calculateBonus(employee, 10.0);
    }

    public static double calculateBonus(Employee employee, double percent) {
        return employee.calculatePay() * percent / 100.0;
    }

    public static String describe(Employee employee) {
        // Pattern matching gives us access to fields specific to each employee type.
        if (employee instanceof HourlyEmployee hourly) {
            return employee.getName() + " worked " + hourly.getHoursWorked() + " hours.";
        }
        if (employee instanceof CommissionEmployee commission) {
            return employee.getName() + " sold GHS " + String.format("%.2f", commission.getSalesTotal()) + ".";
        }
        return employee.getName() + " is on a fixed amount.";
    }
}
