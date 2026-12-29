package msg;

public abstract class NotificationMessageDecorator implements NotificationMessage {
    private final NotificationMessage message;

    public NotificationMessageDecorator(NotificationMessage message) {
        this.message = message;
    }

    @Override
    public String getMessage() {
        return message.getMessage();
    }
}