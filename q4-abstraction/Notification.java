// Justina Asiedu

// 22471287

// q4-abstraction

public abstract class Notification {

    private final String recipient;
    private final String message;

    // Constructor
    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    // Getters
    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    // Abstract methods
    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    // Final send method
    public final String send() {

        if (!isValidRecipient()) {
            return "FAILED: Invalid recipient for "
                    + getChannel() + ": " + recipient;
        }

        String preview;

        if (message.length() > 30) {
            preview = message.substring(0, 30) + "...";
        } else {
            preview = message;
        }

        return "Channel: " + getChannel()
                + " | Recipient: " + recipient
                + " | Message: " + preview
                + " | Cost: GHS "
                + String.format("%.2f", getCost());
    }
}