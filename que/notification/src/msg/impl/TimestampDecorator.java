package msg.impl;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import msg.NotificationMessageDecorator;
import msg.NotificationMessage;

public class TimestampDecorator extends NotificationMessageDecorator {
    private static final DateTimeFormatter FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    private final LocalDateTime timestamp;

    public TimestampDecorator(NotificationMessage message) {
        super(message);
        this.timestamp = LocalDateTime.now();
    }

    @Override
    public String getMessage() {
        return super.getMessage() + "\n[" + timestamp.format(FORMAT) + "]";
    }
}
