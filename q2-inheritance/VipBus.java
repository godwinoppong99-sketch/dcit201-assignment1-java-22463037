// Name: Godwin Oppong | Student ID: 22463037 | Question 2
public class VipBus extends IntercityBus {
    private final boolean hasWifi;

    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi) {
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    @Override
    public double calculateFare(double km) {
        // A VIP bus costs 1.5 times the normal intercity fare.
        return super.calculateFare(km) * 1.5;
    }

    @Override
    public String getDetails() {
        String wifiStatus = "No";
        if (hasWifi) {
            wifiStatus = "Yes";
        }

        return super.getDetails() + " | Wi-Fi: " + wifiStatus;
    }
}
