// Justina Asiedu

// 22471287

// q4-abstraction

import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private List<Notification> notifications;

    // Constructor
    public NotificationService() {
        notifications = new ArrayList<>();
    }

    // Add notification
    public void add(Notification notification) {
        notifications.add(notification);
    }

    // Send all notifications
    public double sendAll() {

        double totalCost = 0.0;

        System.out.println("\n===== SENDING NOTIFICATIONS =====");

        for (Notification notification : notifications) {

            System.out.println(notification.send());

            // Add cost only for valid recipients
            if (notification.isValidRecipient()) {
                totalCost += notification.getCost();
            }
        }

        return totalCost;
    }

    // Schedule valid notifications that support scheduling
    public void scheduleAll(String dateTime) {

        System.out.println("\n===== SCHEDULING NOTIFICATIONS =====");

        for (Notification notification : notifications) {

            if (notification.isValidRecipient()
                    && notification instanceof Schedulable) {

                Schedulable schedulable = (Schedulable) notification;

                System.out.println(
                        schedulable.schedule(dateTime)
                );
            }
        }
    }
}