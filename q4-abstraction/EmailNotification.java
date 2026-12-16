// Name: Godwin Oppong | Student ID: 22463037 | Question 4
public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }
    @Override
    public boolean isValidRecipient() {
        if (getRecipient() == null) {
            return false;
        }

        int at = getRecipient().indexOf('@');
        if (at <= 0) {
            return false;
        }

        int dotAfterAt = getRecipient().indexOf('.', at + 1);
        return dotAfterAt > at + 1;
    }
    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " scheduled for " + dateTime;
    }
}
