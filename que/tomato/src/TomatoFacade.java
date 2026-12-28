import java.time.LocalDateTime;
import java.util.List;

import notification.NotificationService;
import order.Order;
import order.OrderFactory;
import order.OrderManager;
import payment.PaymentStrategy;
import restaurant.MenuItem;
import restaurant.Restaurant;
import restaurant.RestaurantManager;
import user.User;

public class TomatoFacade {
    private final RestaurantManager restaurantManager;
    private final OrderManager orderManager;
    private final NotificationService notificationService;

    public TomatoFacade(RestaurantManager restaurantManager, OrderManager orderManager, NotificationService notificationService) {
        this.restaurantManager = restaurantManager;
        this.orderManager = orderManager;
        this.notificationService = notificationService;
    }

    public void addRestaurant(Restaurant restaurant) {
        restaurantManager.addRestaurant(restaurant);
    }

    public List<Restaurant> searchRestaurants(String location) {
        return restaurantManager.findRestaurantsByLocation(location);
    }

    public void addToCart(User user, Restaurant restaurant, MenuItem item, int quantity) {
        user.getCart().addItem(restaurant, item, quantity);
    }

    public boolean checkoutNow(User user, OrderFactory orderFactory, PaymentStrategy paymentStrategy) {
        return checkout(user, orderFactory, null, paymentStrategy);
    }

    public boolean checkoutScheduled(User user, OrderFactory orderFactory, LocalDateTime scheduleTime, PaymentStrategy paymentStrategy) {
        if (scheduleTime == null) {
            throw new IllegalArgumentException("Scheduled time is required.");
        }
        return checkout(user, orderFactory, scheduleTime, paymentStrategy);
    }

    private boolean checkout(User user, OrderFactory orderFactory, LocalDateTime scheduleTime, PaymentStrategy paymentStrategy) {
        Order order = orderFactory.createOrder(user, scheduleTime);
        if (!paymentStrategy.pay(order.getTotal())) {
            return false;
        }
        orderManager.addOrder(order);
        user.getCart().clear();
        notificationService.notify(order);
        return true;
    }
}