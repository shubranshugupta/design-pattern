package order.impl;

import java.time.LocalDateTime;

import order.Order;
import order.OrderFactory;
import user.User;

public class PickupOrderFactory implements OrderFactory{
    @Override
    public Order createOrder(User user, LocalDateTime scheduleTime){
        return new PickupOrder(user, scheduleTime);
    }
}
