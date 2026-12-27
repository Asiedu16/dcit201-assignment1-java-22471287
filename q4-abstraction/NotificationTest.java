// Justina Asiedu

// 22471287

// q4-abstraction

public class NotificationTest {

    public static void main(String[] args) {

        // Create notification service
        NotificationService service = new NotificationService();

        // 1. Valid SMS notification
        Notification sms = new SmsNotification(
                "0262784859",
                "Your examination results are now available."
        );

        // 2. Valid Email notification
        Notification email = new EmailNotification(
                "eugenekudzedzi@gmail.com",
                "The faculty meeting will take place tomorrow."
        );

        // 3. Valid Push notification
        Notification push = new PushNotification(
                "tok_1234567890",
                "Your assignment deadline is approaching."
        );

        // 4. Invalid recipient (email)
        Notification invalidEmail = new EmailNotification(
                "invalid-email-address",
                "This notification should fail."
        );

        // 5. SMS longer than 160 characters
        StringBuilder builder = new StringBuilder();

        for (int i = 0; i < 161; i++) {
            builder.append("A");
        }

        String longMessage = builder.toString();

        Notification longSms = new SmsNotification(
                "0265069231",
                longMessage
        );

        // Add notifications to service
        service.add(sms);
        service.add(email);
        service.add(push);
        service.add(invalidEmail);
        service.add(longSms);

        // Send all notifications
        double totalCost = service.sendAll();

        // Display total cost
        System.out.println("\nTotal Notification Cost: GHS "
                + String.format("%.2f", totalCost));

        // Schedule notifications
        service.scheduleAll("2026-12-28 09:00 AM");

        System.out.println("\n===== TESTING COMPLETED =====");
    }
}
