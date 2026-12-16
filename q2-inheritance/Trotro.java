// Name: Godwin Oppong | Student ID: 22463037 | Question 2
public class Trotro extends Vehicle {
    private final String route;

    public Trotro(String registrationNumber, int capacity, double baseFare, String route) {
        super(registrationNumber, capacity, baseFare);
        this.route = route;
    }

    @Override
    public double calculateFare(double km) {
        // Trotros use their own rate of GHS 0.80 per kilometre.
        return baseFare + 0.80 * km;
    }

    @Override
    public String getDetails() {
        // Keep the common vehicle details and add the trotro route.
        return super.getDetails() + " | Route: " + route;
    }
}
