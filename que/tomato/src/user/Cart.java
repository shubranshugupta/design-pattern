package user;
import java.util.Map;
import java.util.Collections;
import java.util.LinkedHashMap;

import restaurant.MenuItem;
import restaurant.Restaurant;

public class Cart {
    private Map<MenuItem, Integer> items;
    private Restaurant restaurant;

    public Cart(){
        this.items=new LinkedHashMap<>();
    }

    public void addItem(Restaurant restaurant, MenuItem item, int quantity){
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive.");
        }
        if (this.restaurant != null && this.restaurant != restaurant) {
            throw new IllegalArgumentException("Cart already has items from another restaurant.");
        }
        if (!restaurant.getMenuItems().contains(item)) {
            throw new IllegalArgumentException("Item does not belong to the restaurant menu.");
        }
        this.restaurant = restaurant;
        items.merge(item, quantity, Integer::sum);
    }

    public void removeItem(MenuItem item){
        if (!items.containsKey(item)) {
            throw new IllegalArgumentException("Item not found in cart.");
        }
        
        items.remove(item);
        if (items.isEmpty()) {
            restaurant = null;
        }
    }

    public double getTotalPrice() {
        return items.entrySet().stream()
            .mapToDouble(entry -> entry.getKey().getPrice() * entry.getValue())
            .sum();
    }

    public Map<MenuItem, Integer> getItems(){
        return Collections.unmodifiableMap(items);
    }

    public void clear(){
        restaurant=null;
        items=new LinkedHashMap<>();
    }

    public Restaurant getRestaurant(){ 
        return restaurant;
    }

    public boolean isEmpty(){
        return items.isEmpty();
    }
}
