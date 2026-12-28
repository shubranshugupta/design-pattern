# Food Delivery App (Tomato, a Mini Zomato)

A low-level design of a simplified Zomato, written in Java. Users can find restaurants by location, fill a cart, and place a delivery or pickup order for now or later. The design uses the Strategy, Factory Method, Singleton and Facade patterns, so new payment methods, order types and notification channels can be added without changing the checkout code.

The full problem statement is in [design_a_food_delivery_app_zomato.md](./design_a_food_delivery_app_zomato.md).

## ✅ Features

- Search for restaurants by location, ignoring case
- Add menu items to a cart that accepts items from only one restaurant at a time
- Order for delivery or pickup, either now or at a scheduled time
- Pay by UPI or card
- Get an order confirmation once payment succeeds
- Keep a record of all restaurants and confirmed orders

Payments are stubs that print a message. Live tracking, ratings, discounts, refunds, databases, concurrency and a user interface are out of scope.

## 📐 Class Diagram

```mermaid
classDiagram
    class TomatoFacade {
        +addRestaurant(restaurant)
        +searchRestaurants(location) List~Restaurant~
        +addToCart(user, restaurant, item, quantity)
        +checkoutNow(user, orderFactory, paymentStrategy) boolean
        +checkoutScheduled(user, orderFactory, scheduleTime, paymentStrategy) boolean
    }
    class RestaurantManager {
        <<singleton>>
        +getInstance()$ RestaurantManager
        +addRestaurant(restaurant)
        +findRestaurantsByLocation(location) List~Restaurant~
    }
    class OrderManager {
        <<singleton>>
        +getInstance()$ OrderManager
        +addOrder(order)
        +getOrders() List~Order~
        +getOrdersByUser(user) List~Order~
    }
    class Restaurant {
        -int id
        -String name
        -String location
        -String address
        +addMenuItem(item)
        +getMenuItems() List~MenuItem~
    }
    class MenuItem {
        -int id
        -String name
        -int price
    }
    class User {
        -int id
        -String name
        -String address
        -String location
        +getCart() Cart
    }
    class Cart {
        +addItem(restaurant, item, quantity)
        +removeItem(item)
        +getTotalPrice() double
        +clear()
    }
    class Order {
        <<abstract>>
        -int id
        -double totalPrice
        -LocalDateTime scheduleTime
        +getType()* String
        +getAddress()* String
    }
    class DeliveryOrder
    class PickupOrder
    class OrderFactory {
        <<interface>>
        +createOrder(user, scheduleTime) Order
    }
    class DeliveryOrderFactory
    class PickupOrderFactory
    class PaymentStrategy {
        <<interface>>
        +pay(amount) boolean
    }
    class UPIPaymentStrategy
    class CardPaymentStrategy
    class NotificationService {
        <<interface>>
        +notify(order)
    }
    class ConsoleNotification

    TomatoFacade --> RestaurantManager
    TomatoFacade --> OrderManager
    TomatoFacade --> NotificationService
    TomatoFacade ..> OrderFactory : uses
    TomatoFacade ..> PaymentStrategy : uses

    RestaurantManager "1" o-- "*" Restaurant
    Restaurant "1" *-- "*" MenuItem
    User "1" *-- "1" Cart
    Cart "*" --> "0..1" Restaurant
    Cart "*" o-- "*" MenuItem

    OrderManager "1" o-- "*" Order
    Order "*" --> "1" User
    Order "*" --> "1" Restaurant
    Order "*" o-- "*" MenuItem
    Order <|-- DeliveryOrder
    Order <|-- PickupOrder

    OrderFactory <|.. DeliveryOrderFactory
    OrderFactory <|.. PickupOrderFactory
    DeliveryOrderFactory ..> DeliveryOrder : creates
    PickupOrderFactory ..> PickupOrder : creates

    PaymentStrategy <|.. UPIPaymentStrategy
    PaymentStrategy <|.. CardPaymentStrategy
    NotificationService <|.. ConsoleNotification
    NotificationService ..> Order : uses
```

`MainClass` is the client that creates and connects these objects. It is left out of the diagram, along with simple getters, to keep it readable.

## 🧩 Classes

| Class | Responsibility |
|---|---|
| [`TomatoFacade`](./src/TomatoFacade.java) | Entry point for the client. Runs search, cart and checkout steps in the right order |
| [`RestaurantManager`](./src/restaurant/RestaurantManager.java) | Keeps all restaurants and searches them by location |
| [`Restaurant`](./src/restaurant/Restaurant.java) | Holds a restaurant's details and its menu |
| [`MenuItem`](./src/restaurant/MenuItem.java) | A dish with its price. Belongs to one restaurant |
| [`User`](./src/user/User.java) | Holds a user's details and owns their cart |
| [`Cart`](./src/user/Cart.java) | Holds items and quantities, and enforces the one-restaurant rule |
| [`Order`](./src/order/Order.java) | Abstract class with everything the order types share. Rejects empty carts and past times |
| [`DeliveryOrder`](./src/order/impl/DeliveryOrder.java), [`PickupOrder`](./src/order/impl/PickupOrder.java) | Order types. Delivery uses the user's address, pickup uses the restaurant's |
| [`OrderFactory`](./src/order/OrderFactory.java) | Interface for creating an order |
| [`DeliveryOrderFactory`](./src/order/impl/DeliveryOrderFactory.java), [`PickupOrderFactory`](./src/order/impl/PickupOrderFactory.java) | Create one order type each |
| [`OrderManager`](./src/order/OrderManager.java) | Keeps all confirmed orders |
| [`PaymentStrategy`](./src/payment/PaymentStrategy.java) | Interface for paying. Returns whether the payment succeeded |
| [`UPIPaymentStrategy`](./src/payment/impl/UPIPaymentStrategy.java), [`CardPaymentStrategy`](./src/payment/impl/CardPaymentStrategy.java) | Payment methods. Both only print a message |
| [`NotificationService`](./src/notification/NotificationService.java) | Interface for telling the user about a confirmed order |
| [`ConsoleNotification`](./src/notification/impl/ConsoleNotification.java) | Prints the order details to the console |

## 🛒 Checkout Flow

1. The order factory creates the order, which copies the items and total from the cart.
2. The payment strategy charges the total.
3. If payment fails, checkout returns `false`. The cart keeps its items, and nothing is recorded or sent.
4. If payment succeeds, the order is recorded, the cart is emptied, and the user is notified.

The notification comes last, so a problem with it cannot lose a paid order.

## 🎨 Design Patterns

| Pattern | Where | Why |
|---|---|---|
| [Strategy](../../behavioural/strategy) | `PaymentStrategy` | Checkout works with any payment method, without checking its type |
| [Factory Method](../../creational/factory) | `OrderFactory` | Checkout creates orders without knowing their concrete class |
| [Singleton](../../creational/singleton) | `RestaurantManager`, `OrderManager` | There is one shared record of restaurants and orders |
| [Facade](../../structural/facade) | `TomatoFacade` | The client uses one class instead of coordinating many |

## 🧱 SOLID Principles

- **Single Responsibility**: the cart, orders, payment, notification and records are handled by separate classes.
- **Open/Closed**: a new payment method, order type or notification channel is a new class. `TomatoFacade` does not change.
- **Liskov Substitution**: any `Order`, `PaymentStrategy` or `NotificationService` can replace another without type checks.
- **Interface Segregation**: each interface has a single method, so no class implements something it does not need.
- **Dependency Inversion**: `TomatoFacade` depends on interfaces for payment, order creation and notification, and all of them are passed in.

## 🔌 Extending the Design

To add a payment method, implement `PaymentStrategy`:

```java
package payment.impl;

import payment.PaymentStrategy;

public class WalletPaymentStrategy implements PaymentStrategy {
    private double balance;

    public WalletPaymentStrategy(double balance) {
        this.balance = balance;
    }

    @Override
    public boolean pay(double amount) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        System.out.println("Paid " + amount + " using Wallet");
        return true;
    }
}
```

Then pass it to checkout:

```java
app.checkoutNow(user, new DeliveryOrderFactory(), new WalletPaymentStrategy(500));
```

To add an order type such as dine-in, extend `Order` and add a matching `OrderFactory`. To add a channel such as SMS, implement `NotificationService` and pass it to the `TomatoFacade` constructor.

## ▶️ Running the Example

You need a Java Development Kit (JDK) 8 or later. From this directory:

```shell
cd src
javac -d ../bin MainClass.java
java -cp ../bin MainClass
```

With JDK 8, create the `bin` directory first if it does not exist.

The program sets up five restaurants in three cities and two users. It prints the search results, then places two orders:

```text
--- Asha: delivery now, paid by UPI ---
Cart total: Rs. 330.0
Item rejected: Cart already has items from another restaurant.
Paid 330.0 using UPI: asha@upi
Order #1 confirmed for Asha
  Restaurant: Spice Garden
  Items:
    Paneer Tikka x1
    Butter Naan x2
  Type: Delivery, 12 MG Road, Delhi
  Time: Now
  Total: Rs. 330.0

--- Rahul: scheduled pickup, paid by card ---
First payment successful: false, cart total: Rs. 290.0
Paid 290.0 using Card: ****1234
Order #3 confirmed for Rahul
  Restaurant: Dosa Corner
  Items:
    Masala Dosa x2
    Filter Coffee x1
  Type: Pickup, 8 Linking Road, Mumbai
  Time: 2026-12-29T19:30
  Total: Rs. 290.0

Confirmed orders: 2
```

The scheduled time is always 7:30 pm on the day after you run it. Order #2 is missing because its payment failed on purpose, to show that the cart keeps its items.

## ⚖️ Trade-offs

- **The managers are singletons.** This gives one shared record, but the data also stays around between tests. Passing the managers into `TomatoFacade` keeps the dependency visible.
- **Order IDs are assigned before payment.** This keeps `Order` simple, but failed payments leave gaps in the numbering.
- **Each order type needs its own factory.** Today a factory only calls a constructor, so this is extra code in return for a checkout that never checks order types.
- **There is only one notification channel at a time.** Sending SMS and email together would need a list of services, or the [Observer](../../behavioural/observer) pattern.
- **Money is stored as `int` prices and `double` totals.** This is fine for whole rupees, but a real app should use `BigDecimal` or count in paise.
