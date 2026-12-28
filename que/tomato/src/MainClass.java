import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import notification.impl.ConsoleNotification;
import order.OrderManager;
import order.impl.DeliveryOrderFactory;
import order.impl.PickupOrderFactory;
import payment.impl.CardPaymentStrategy;
import payment.impl.UPIPaymentStrategy;
import restaurant.MenuItem;
import restaurant.Restaurant;
import restaurant.RestaurantManager;
import user.User;

public class MainClass {
    public static void main(String[] args) {
        OrderManager orderManager = OrderManager.getInstance();
        TomatoFacade app = new TomatoFacade(RestaurantManager.getInstance(), orderManager, new ConsoleNotification());

        addRestaurants(app);
        addDishes(app);
        List<User> users = createUsers();

        showRestaurants(app);
        placeDeliveryOrder(app, users.get(0));
        placeScheduledPickupOrder(app, users.get(1));

        System.out.println("\nConfirmed orders: " + orderManager.getOrders().size());
    }

    private static void addRestaurants(TomatoFacade app) {
        app.addRestaurant(new Restaurant("Spice Garden", "Delhi", "5 Connaught Place, Delhi"));
        app.addRestaurant(new Restaurant("Delhi Zaika", "Delhi", "21 Karol Bagh, Delhi"));
        app.addRestaurant(new Restaurant("Dosa Corner", "Mumbai", "8 Linking Road, Mumbai"));
        app.addRestaurant(new Restaurant("Vada Pav House", "Mumbai", "14 Dadar West, Mumbai"));
        app.addRestaurant(new Restaurant("Biryani Hub", "Bangalore", "3 Indiranagar, Bangalore"));
    }

    private static void addDishes(TomatoFacade app) {
        Restaurant spiceGarden = findRestaurant(app, "Delhi", "Spice Garden");
        spiceGarden.addMenuItem(new MenuItem("Paneer Tikka", 250));
        spiceGarden.addMenuItem(new MenuItem("Butter Naan", 40));
        spiceGarden.addMenuItem(new MenuItem("Dal Makhani", 200));
        spiceGarden.addMenuItem(new MenuItem("Jeera Rice", 120));
        spiceGarden.addMenuItem(new MenuItem("Gulab Jamun", 80));

        Restaurant delhiZaika = findRestaurant(app, "Delhi", "Delhi Zaika");
        delhiZaika.addMenuItem(new MenuItem("Chole Bhature", 150));
        delhiZaika.addMenuItem(new MenuItem("Butter Naan", 35));
        delhiZaika.addMenuItem(new MenuItem("Rajma Chawal", 140));
        delhiZaika.addMenuItem(new MenuItem("Aloo Tikki", 70));
        delhiZaika.addMenuItem(new MenuItem("Lassi", 60));

        Restaurant dosaCorner = findRestaurant(app, "Mumbai", "Dosa Corner");
        dosaCorner.addMenuItem(new MenuItem("Masala Dosa", 120));
        dosaCorner.addMenuItem(new MenuItem("Filter Coffee", 50));
        dosaCorner.addMenuItem(new MenuItem("Idli Sambar", 80));
        dosaCorner.addMenuItem(new MenuItem("Medu Vada", 70));
        dosaCorner.addMenuItem(new MenuItem("Onion Uttapam", 110));

        Restaurant vadaPavHouse = findRestaurant(app, "Mumbai", "Vada Pav House");
        vadaPavHouse.addMenuItem(new MenuItem("Vada Pav", 30));
        vadaPavHouse.addMenuItem(new MenuItem("Masala Dosa", 100));
        vadaPavHouse.addMenuItem(new MenuItem("Misal Pav", 90));
        vadaPavHouse.addMenuItem(new MenuItem("Pav Bhaji", 130));
        vadaPavHouse.addMenuItem(new MenuItem("Masala Chai", 20));

        Restaurant biryaniHub = findRestaurant(app, "Bangalore", "Biryani Hub");
        biryaniHub.addMenuItem(new MenuItem("Veg Biryani", 220));
        biryaniHub.addMenuItem(new MenuItem("Butter Naan", 45));
        biryaniHub.addMenuItem(new MenuItem("Paneer Biryani", 260));
        biryaniHub.addMenuItem(new MenuItem("Mirchi Salan", 90));
        biryaniHub.addMenuItem(new MenuItem("Raita", 40));
    }

    private static List<User> createUsers() {
        List<User> users = new ArrayList<>();
        users.add(new User("Asha", "12 MG Road, Delhi", "Delhi"));
        users.add(new User("Rahul", "7 Hill Road, Mumbai", "Mumbai"));
        return users;
    }

    private static void showRestaurants(TomatoFacade app) {
        System.out.println("--- Search ---");
        printRestaurants(app, "Delhi");
        printRestaurants(app, "Mumbai");
        printRestaurants(app, "Bangalore");
        printRestaurants(app, "Pune");
    }

    private static void placeDeliveryOrder(TomatoFacade app, User user) {
        System.out.println("\n--- " + user.getName() + ": delivery now, paid by UPI ---");
        Restaurant spiceGarden = findRestaurant(app, "Delhi", "Spice Garden");
        Restaurant delhiZaika = findRestaurant(app, "Delhi", "Delhi Zaika");

        app.addToCart(user, spiceGarden, findDish(spiceGarden, "Paneer Tikka"), 1);
        app.addToCart(user, spiceGarden, findDish(spiceGarden, "Butter Naan"), 2);
        System.out.println("Cart total: Rs. " + user.getCart().getTotalPrice());

        MenuItem choleBhature = findDish(delhiZaika, "Chole Bhature");
        try {
            app.addToCart(user, delhiZaika, choleBhature, 1);
        } catch (IllegalArgumentException e) {
            System.out.println("Item rejected: " + e.getMessage());
        }
        app.checkoutNow(user, new DeliveryOrderFactory(), new UPIPaymentStrategy("asha@upi"));
    }

    private static void placeScheduledPickupOrder(TomatoFacade app, User user) {
        System.out.println("\n--- " + user.getName() + ": scheduled pickup, paid by card ---");
        Restaurant dosaCorner = findRestaurant(app, "Mumbai", "Dosa Corner");

        app.addToCart(user, dosaCorner, findDish(dosaCorner, "Masala Dosa"), 2);
        app.addToCart(user, dosaCorner, findDish(dosaCorner, "Filter Coffee"), 1);
        LocalDateTime tomorrowEvening = LocalDateTime.now().plusDays(1).withHour(19).withMinute(30)
                .withSecond(0).withNano(0);

        boolean paid = app.checkoutScheduled(user, new PickupOrderFactory(), tomorrowEvening, amount -> false);
        System.out.println("First payment successful: " + paid + ", cart total: Rs. "
                + user.getCart().getTotalPrice());

        app.checkoutScheduled(user, new PickupOrderFactory(), tomorrowEvening,
                new CardPaymentStrategy("4111111111111234"));
    }
    
    private static Restaurant findRestaurant(TomatoFacade app, String location, String name) {
        for (Restaurant restaurant : app.searchRestaurants(location)) {
            if (restaurant.getName().equals(name)) {
                return restaurant;
            }
        }
        throw new IllegalArgumentException("Restaurant not found: " + name);
    }

    private static MenuItem findDish(Restaurant restaurant, String name) {
        for (MenuItem item : restaurant.getMenuItems()) {
            if (item.getName().equals(name)) {
                return item;
            }
        }
        throw new IllegalArgumentException("Dish not found: " + name);
    }

    private static void printRestaurants(TomatoFacade app, String location) {
        List<Restaurant> restaurants = app.searchRestaurants(location);
        System.out.println("Restaurants in " + location + ": " + restaurants.size());
        for (Restaurant restaurant : restaurants) {
            System.out.println("  " + restaurant.getName());
            for (MenuItem item : restaurant.getMenuItems()) {
                System.out.println("    " + item.getName() + " - Rs. " + item.getPrice());
            }
        }
    }
}
