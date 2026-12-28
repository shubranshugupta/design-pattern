package order;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.time.LocalDateTime;

import user.Cart;
import user.User;
import restaurant.MenuItem;
import restaurant.Restaurant;

public abstract class Order {
    private static int idCounter=0;

    private final int id;
    private final Restaurant restaurant;
    private final User user;
    private final Map<MenuItem, Integer> items;
    private final double totalPrice;
    private final LocalDateTime scheduleTime;

    protected Order(User user, LocalDateTime scheduleTime){
        Cart cart=user.getCart();
        if(cart.isEmpty()){
            throw new IllegalArgumentException("Cannot order with an empty cart");
        }
        if(scheduleTime!=null && scheduleTime.isBefore(LocalDateTime.now())){
            throw new IllegalArgumentException("Scheduled time must be in the future.");
        }

        this.id=++idCounter;
        this.user=user;
        this.restaurant=cart.getRestaurant();
        this.items=new LinkedHashMap<>(cart.getItems());
        this.totalPrice=cart.getTotalPrice();
        this.scheduleTime=scheduleTime;
    }

    public abstract String getType();
    public abstract String getAddress();

    public int getId(){
        return id;
    }

    public User getUser(){
        return user;
    }

    public Restaurant getRestaurant(){
        return restaurant;
    }

    public Map<MenuItem, Integer> getItems(){
        return Collections.unmodifiableMap(items);
    }

    public double getTotal(){
        return totalPrice;
    }

    public LocalDateTime getScheduleTime(){
        return scheduleTime;
    }

    public boolean isScheduled(){
        return scheduleTime!=null;
    }
}
