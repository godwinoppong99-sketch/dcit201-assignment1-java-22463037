// Name: Godwin Oppong | Student ID: 22463037 | Question 4
public class PushNotification extends Notification {
    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push";
    }
    @Override
    public boolean isValidRecipient() {
        if (getRecipient() == null) {
            return false;
        }

        boolean hasPrefix = getRecipient().startsWith("tok_");
        boolean isLongEnough = getRecipient().length() >= 12;
        return hasPrefix && isLongEnough;
    }
    @Override
    public double getCost() {
        return 0.0;
    }
}
