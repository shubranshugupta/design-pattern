package notification.impl;

import notification.NotificationService;
import order.Order;

public class ConsoleNotification implements NotificationService {
    @Override
    public void notify(Order order){
        System.out.println("Order #" + order.getId() + " confirmed for " + order.getUser().getName());
        System.out.println("  Restaurant: " + order.getRestaurant().getName());
        System.out.println("  Items:");
        order.getItems()
            .forEach((item, qty) -> System.out.println("    " + item.getName() + " x" + qty));
        System.out.println("  Type: " + order.getType() + ", " + order.getAddress());
        System.out.println("  Time: " + (order.getScheduleTime() == null ? "Now" : order.getScheduleTime()));
        System.out.println("  Total: Rs. " + order.getTotal());
    }
}
