import msg.NotificationMessage;
import msg.impl.SignatureDecorator;
import msg.impl.SimpleNotificationMessage;
import msg.impl.TimestampDecorator;

import channel.impl.EmailStrategy;
import channel.impl.PopUpStrategy;
import channel.impl.SmsStrategy;
import observer.Observable;
import observer.impl.Logger;
import observer.impl.NotificationEngine;
import observer.impl.NotificationObservable;

public class MainClass {
    public static void main(String[] args) {
        NotificationEngine engine = new NotificationEngine();
        engine.addStrategy(new EmailStrategy("asha@example.com"));
        engine.addStrategy(new SmsStrategy("+91 00000 00000"));
        engine.addStrategy(new PopUpStrategy("Order update"));

        Observable observable = new NotificationObservable();
        observable.addObserver(Logger.getInstance());
        observable.addObserver(engine);

        NotificationSystem system = new NotificationSystem(observable);

        NotificationMessage message = new SimpleNotificationMessage("Your order has been shipped!");
        message = new TimestampDecorator(message);
        message = new SignatureDecorator(message, "Customer Care");
        system.sendNotification(message);

        NotificationMessage message2 = new SimpleNotificationMessage("Your order has been delivered!");
        message2 = new TimestampDecorator(message2);
        system.sendNotification(message2);
        
        System.out.println("Sent so far: " + system.getHistory().size());
    }
}