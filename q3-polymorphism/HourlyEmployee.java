// Name: Godwin Oppong | Student ID: 22463037 | Question 3
public class HourlyEmployee extends Employee {
    private final double hourlyRate;
    private final double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0.0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculatePay() {
        if (hoursWorked <= 160.0) {
            return hoursWorked * hourlyRate;
        }

        double regularPay = 160.0 * hourlyRate;
        double overtimeHours = hoursWorked - 160.0;
        double overtimePay = overtimeHours * hourlyRate * 1.5;

        return regularPay + overtimePay;
    }

    @Override
    public String getRole() {
        return "Hourly";
    }

    public double getHoursWorked() {
        return hoursWorked;
    }
}
