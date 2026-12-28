package notification;
import order.Order;

public interface NotificationService {
    void notify(Order order);
}
