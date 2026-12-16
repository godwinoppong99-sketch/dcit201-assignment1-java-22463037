// Name: Godwin Oppong | Student ID: 22463037 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        // Add one notification for each channel, plus an invalid email address.
        service.add(new SmsNotification("0241234567", "Your registration is confirmed. Thank you for choosing our service."));
        service.add(new SmsNotification("0551234567", "This long SMS demonstrates charging by each block of 160 characters. "
                + "The second part makes the message exceed one hundred and sixty characters, so it costs GHS 0.10."));
        service.add(new EmailNotification("ama@example.com", "Your course materials are now available."));
        service.add(new PushNotification("tok_abcdef12345", "A new notice is available in your student portal."));
        service.add(new EmailNotification("invalid-address", "This message has an invalid recipient."));
        double totalCost = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", totalCost);
        service.scheduleAll("2026-12-17 09:00");
    }
}
