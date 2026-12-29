package observer.impl;

import java.util.List;
import java.util.ArrayList;

import channel.NotificationStrategy;
import observer.Observer;

public class NotificationEngine implements Observer {
    private final List<NotificationStrategy> strategies;

    public NotificationEngine() {
        this.strategies = new ArrayList<>();
    }

    public void addStrategy(NotificationStrategy strategy) {
        strategies.add(strategy);
    }

    public void removeStrategy(NotificationStrategy strategy) {
        strategies.remove(strategy);
    }

    @Override
    public void update(String message) {
        strategies.forEach(strategy -> sendSafely(strategy, message));
    }

    private void sendSafely(NotificationStrategy strategy, String message) {
        try {
            strategy.send(message);
        } catch (RuntimeException e) {
            System.err.println(strategy.getClass().getSimpleName() + " failed: " + e.getMessage());
        }
    }
}
