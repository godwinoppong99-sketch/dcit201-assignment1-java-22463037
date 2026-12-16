// Name: Godwin Oppong | Student ID: 22463037 | Question 2
public class Taxi extends Vehicle {
    private final boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double normalFare = super.calculateFare(km);

        if (airConditioned) {
            return normalFare * 1.20;
        }

        return normalFare;
    }

    @Override
    public String getDetails() {
        String airConditioning = "No";
        if (airConditioned) {
            airConditioning = "Yes";
        }

        return super.getDetails() + " | A/C: " + airConditioning;
    }
}
