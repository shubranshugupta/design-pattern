package channel.impl;

import channel.NotificationStrategy;

public class SmsStrategy implements NotificationStrategy {
    private final String phoneNumber;

    public SmsStrategy(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    @Override
    public void send(String message) {
        System.out.println("[SMS] To " + phoneNumber + ":\n" + message);
    }
}
