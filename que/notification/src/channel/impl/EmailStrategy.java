package channel.impl;

import channel.NotificationStrategy;

public class EmailStrategy implements NotificationStrategy {
    private final String emailAddress;

    public EmailStrategy(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    @Override
    public void send(String message) {
        System.out.println("[EMAIL] To " + emailAddress + ":\n" + message);
    }
}
