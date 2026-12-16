// Name: Godwin Oppong | Student ID: 22463037 | Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.0, "Legon - Circle"),
            new Taxi("GW-5678-25", 4.0, true),
            new IntercityBus("GT-2468-26", 50, 20.0, "City Express"),
            new VipBus("GS-1357-27", 32, 40.0, "VIP Jeoun", true)
        };

        // The array uses the parent type, but each object calculates its own fare.
        for (Vehicle vehicle : vehicles) {
            System.out.printf("%s | 20 km fare: GHS %.2f%n", vehicle.getDetails(), vehicle.calculateFare(20));
        }
    }
}
