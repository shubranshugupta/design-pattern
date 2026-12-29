package msg.impl;

import msg.NotificationMessageDecorator;
import msg.NotificationMessage;

public class SignatureDecorator extends NotificationMessageDecorator {
    private final String signature;

    public SignatureDecorator(NotificationMessage message, String signature) {
        super(message);
        this.signature = signature;
    }

    @Override
    public String getMessage() {
        return super.getMessage() + "\n- " + signature;
    }
}
