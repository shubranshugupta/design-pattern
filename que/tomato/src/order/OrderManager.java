package order;

import java.util.List;
import java.util.stream.Collectors;

import user.User;

import java.util.ArrayList;
import java.util.Collections;

public class OrderManager {
    private static volatile OrderManager instance;
    private List<Order> orders;

    private OrderManager(){
        orders = new ArrayList<>();
    }

    public static OrderManager getInstance(){
        if(instance==null){
            synchronized(OrderManager.class){
                if(instance==null){
                    instance=new OrderManager();
                }
            }
        }
        return instance;
    }

     public void addOrder(Order order) {
        orders.add(order);
    }

    public List<Order> getOrders() {
        return Collections.unmodifiableList(orders);
    }

    public List<Order> getOrdersByUser(User user) {
        return orders.stream()
                .filter(order -> order.getUser() == user)
                .collect(Collectors.toList());
    }
}
