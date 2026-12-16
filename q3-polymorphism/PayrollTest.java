// Name: Godwin Oppong | Student ID: 22463037 | Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "ST001", 5000.0),
            new HourlyEmployee("Kojo Asare", "ST002", 20.0, 170.0),
            new CommissionEmployee("Esi Boateng", "ST003", 2000.0, 10000.0, 0.05),
            new Intern("Yaw Owusu", "ST004")
        };

        // Each item is an Employee, but calculates its pay in its own way.
        for (Employee employee : staff) {
            System.out.println(employee);
        }
        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Ama 10%% bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("Ama 15%% bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0], 15.0));
        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
