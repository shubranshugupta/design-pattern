package order.impl;

import java.time.LocalDateTime;

import user.User;
import order.Order;

public class DeliveryOrder extends Order {
    public DeliveryOrder(User user, LocalDateTime scheduleTime){
        super(user, scheduleTime);
    }

    @Override
    public String getType(){
        return "Delivery";
    }

    @Override
    public String getAddress(){
        return getUser().getAddress();
    }
}
