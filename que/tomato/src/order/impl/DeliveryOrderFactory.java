package order.impl;

import java.time.LocalDateTime;

import order.Order;
import order.OrderFactory;
import user.User;

public class DeliveryOrderFactory implements OrderFactory {
    @Override
    public Order createOrder(User user, LocalDateTime scheduleTime){
        return new DeliveryOrder(user, scheduleTime);
    }
}
