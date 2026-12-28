package order.impl;

import java.time.LocalDateTime;

import order.Order;
import user.User;

public class PickupOrder extends Order{
    public PickupOrder(User user, LocalDateTime scheduleTime){
        super(user, scheduleTime);
    }

    @Override
    public String getType(){
        return "Pickup";
    }

    @Override
    public String getAddress(){
        return getRestaurant().getAddress();
    }
}
