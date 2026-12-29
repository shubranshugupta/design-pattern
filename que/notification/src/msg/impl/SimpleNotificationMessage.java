package msg.impl;

import msg.NotificationMessage;

public class SimpleNotificationMessage implements NotificationMessage {
    private final String message;

    public SimpleNotificationMessage(String message) {
        this.message = message;
    }

    @Override
    public String getMessage() {
        return message;
    }
    
}
