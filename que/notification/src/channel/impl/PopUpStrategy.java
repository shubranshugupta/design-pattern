package channel.impl;

import channel.NotificationStrategy;

public class PopUpStrategy implements NotificationStrategy {
    private final String title;

    public PopUpStrategy(String title) {
        this.title = title;
    }

    @Override
    public void send(String message) {
        System.out.println("[Pop-up] " + title + ":\n" + message);
    }
}
