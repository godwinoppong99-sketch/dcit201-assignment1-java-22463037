// Name: Godwin Oppong | Student ID: 22463037 | Question 4
public class SmsNotification extends Notification implements Schedulable {
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }
    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null && getRecipient().matches("0\\d{9}");
    }
    @Override
    public double getCost() {
        int messageLength = getMessage().length();
        int numberOfBlocks = (messageLength + 159) / 160;
        return 0.05 * numberOfBlocks;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}
