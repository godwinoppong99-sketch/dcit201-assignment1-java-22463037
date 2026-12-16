// Name: Godwin Oppong | Student ID: 22463037 | Question 2
public class Vehicle {
    public static final double RATE_PER_KM = 1.50;

    // These fields are private so subclasses use getters to read them.
    private final String registrationNumber;
    private final int capacity;
    protected double baseFare;

    public Vehicle(String registrationNumber, int capacity, double baseFare) {
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    public final String getRegistrationNumber() {
        return registrationNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    public double calculateFare(double km) {
        return baseFare + RATE_PER_KM * km;
    }

    public String getDetails() {
        return "Reg: " + registrationNumber + " | Capacity: " + capacity;
    }
}
