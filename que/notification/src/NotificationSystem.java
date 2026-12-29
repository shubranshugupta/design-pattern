import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import msg.NotificationMessage;
import observer.Observable;

public class NotificationSystem {
    private final Observable observable;
    private final List<NotificationMessage> history = new ArrayList<>();

    public NotificationSystem(Observable observable) {
        this.observable = observable;
    }

    public void sendNotification(NotificationMessage message) {
        history.add(message);
        observable.notifyObservers(message.getMessage());
    }

    public List<NotificationMessage> getHistory() {
        return Collections.unmodifiableList(history);
    }
}