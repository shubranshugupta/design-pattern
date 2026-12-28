# LLD Mock Interview: Design a Food Delivery App (Tomato, a Mini Zomato)

* **Difficulty:** Medium
* **Target Time:** 60 minutes
* **Focus Areas:** OOP modeling, class relationships, SOLID principles, design patterns, extensibility
* **Reference:** *Build Zomato Food Delivery App | System Design* (Coder Army – Lecture 11)

> **How to use this file:** If you are practising, read only **Part A** and attempt the problem first. **Part B** is for the interviewer and gives away parts of the solution.

---

# Part A: For the Candidate

## 1. Problem Statement

Design and implement the core classes of **Tomato**, an online food delivery app similar to Zomato or Swiggy.

A user finds a restaurant by location, adds items from its menu to a cart, and checks out. The order can be delivered or picked up, and placed now or scheduled for later. The user pays, and the app confirms the order with a notification.

The team expects to add **new payment methods**, **new order types** and **new notification channels** regularly, so your design should make all three easy.

## 2. Functional Requirements

1. **Restaurants and menus.** A restaurant has a name, a location and a menu. Each menu item has a code, a name and a price.
2. **Search.** A user can find restaurants by location.
3. **Cart.** Each user has one cart. They can add menu items to it and see the total cost. A cart holds items from **only one restaurant at a time**.
4. **Checkout.** A user turns their cart into an order by choosing:
   * **How they get it:** delivery, which needs the user's address, or pickup, which needs the restaurant's address
   * **When they want it:** now, or at a scheduled future time
5. **Payment.** A user pays by UPI or credit card. A stub that prints a message is enough for each.
6. **Notification.** When payment succeeds, the user receives the order details. Printing them to the console is enough.
7. **Records.** The app keeps track of all registered restaurants and all confirmed orders.

## 3. Design Constraints

* Adding a new payment method, such as a wallet or net banking, must not require changes to the checkout code. Only the client code that selects it may change.
* Adding a new order type or notification channel should require as few changes to existing classes as possible.
* Do not use `if-else` or `switch` chains to check payment or order types.
* The client should be able to complete the whole flow without knowing how the internal classes work together.

## 4. Out of Scope

Live tracking of delivery partners, ratings and reviews, discounts and surge pricing, order cancellation and refunds, real payment gateways, databases, concurrency, and any user interface.

## 5. Example

Two restaurants are registered:

| Restaurant | Location | Menu |
|---|---|---|
| Spice Garden | Delhi | `P1` Paneer Tikka ₹250, `N1` Butter Naan ₹40 |
| Dosa Corner | Mumbai | `D1` Masala Dosa ₹120 |

A user named Asha, who lives in Delhi, then does the following:

1. Searches for restaurants in `Delhi` and finds Spice Garden
2. Adds one `P1` and two `N1` to the cart, for a total of ₹330
3. Checks out for delivery, now
4. Pays by UPI

The program prints something like this. The exact wording is up to you:

```text
Restaurants in Delhi: Spice Garden
Cart total: ₹330
Paid ₹330 using UPI
Order #1 confirmed for Asha
  Restaurant: Spice Garden
  Items: Paneer Tikka x1, Butter Naan x2
  Type: Delivery to 12 MG Road, Delhi
  Time: Now
  Total: ₹330
```

## 6. Expected Behaviour

Your solution should handle these cases:

| Case | Expected result |
|---|---|
| Search a location with no restaurants | An empty result, with no error |
| Add an item from a second restaurant to the cart | The item is rejected and the cart does not change |
| Check out with an empty cart | The checkout is rejected and no order is created |
| Schedule an order for a time in the past | The checkout is rejected and the cart does not change |
| Payment succeeds | The order is recorded, the user is notified once and the cart is emptied |
| Payment fails | The order is not confirmed, no notification is sent and the cart keeps its items |
| Two users shop at the same time | Items in one cart never appear in the other |

## 7. Deliverables

1. A short list of **clarifying questions and assumptions**.
2. A **walkthrough of the main flow**, from opening the app to a confirmed order.
3. A **class diagram** showing classes, interfaces, key methods and relationships.
4. **Working code** in Java, or another object-oriented language.
5. A **`main()` method** that runs the example above, plus one scheduled pickup order paid by credit card.

### Suggested timing

| Time | Activity |
|---|---|
| 0–5 min | Clarify requirements |
| 5–10 min | Walk through the main flow |
| 10–20 min | Identify classes and draw the diagram |
| 20–45 min | Write the code |
| 45–60 min | Follow-up questions |

---

# Part B: For the Interviewer

**Spoilers below.** Stop here if you have not attempted the problem yet.

## 8. Answers to Likely Clarifying Questions

Share these only when the candidate asks.

| Question | Answer |
|---|---|
| How does location search work? | Match the city name, ignoring case. No maps or distances |
| Can a user add the same item more than once? | Yes. How to represent the quantity is up to the candidate |
| Can items be removed from the cart? | Not required. The user can clear the whole cart |
| When is a scheduled order paid for? | At checkout, the same as an immediate order |
| Does something need to run when the scheduled time arrives? | No. Storing the time is enough |
| Can a payment be split across methods? | No. One method per order |
| Are there taxes or delivery fees? | No. The total is the sum of the item prices |
| Does the restaurant get notified as well? | Not now. It may come later |

## 9. Follow-Up Questions

Ask one or two from each level, based on how the candidate is doing.

### Level 1: Modeling

1. What are the relationships between `User` and `Cart`, `Restaurant` and `MenuItem`, and `Order` and `User` or `Restaurant`?
   * *Look for:* composition for the first two, because a cart or menu item has no life without its owner. An order only refers to a user and a restaurant, so association fits there.
2. Where do you enforce the one-restaurant rule, and why there?
   * *Look for:* inside the cart, so that no caller can bypass it.
3. Should the cart store `MenuItem` objects, or only item codes and quantities?
   * *Look for:* objects are simple to work with in memory. Codes always give the latest price but need a lookup.

### Level 2: Design patterns

4. **Payments:** We will add wallets and cash on delivery next quarter. What changes?
   * *Look for:* a payment interface with one class per method, passed in at checkout (Strategy). A strong candidate notices that cash on delivery is not paid at checkout, so "payment succeeded" needs a wider meaning.
5. **Order creation:** An order is delivery or pickup, and also now or scheduled. How do you keep creation out of the checkout code?
   * *Look for:* a factory, such as `NowOrderFactory` and `ScheduledOrderFactory`, each creating a `DeliveryOrder` or `PickupOrder`. Watch for one subclass per combination, such as `ScheduledPickupOrder`, which multiplies with every new option.
6. **Shared state:** Should there be more than one restaurant manager or order manager? How do you guarantee it?
   * *Look for:* Singleton as one answer, along with its costs: hidden dependencies, shared state between tests and thread-safe creation. Creating one instance and passing it in is an equally good answer.
7. **Client code:** Should `main()` talk to the managers, factories, payments and notifications directly?
   * *Look for:* one entry point that coordinates them (Facade), with the actual rules staying in the other classes.

### Level 3: Trade-offs and changing requirements

8. We now want to send SMS, email and push notifications together, and to tell the restaurant too. What changes in your design?
   * *Look for:* several listeners reacting to one "order placed" event (Observer), with a class per channel.
9. A restaurant raises a price after an order is placed. What does the old order show?
   * *Look for:* the price that was paid. The order must copy the prices, because a shared `MenuItem` reference would change its history.
10. When exactly do you empty the cart, and what would go wrong if you did it earlier?
    * *Look for:* only after payment succeeds. Otherwise a failed payment loses the user's cart. The order also needs its own copy of the items, or emptying the cart empties the order.
11. Payment succeeds, but sending the notification fails. What should happen?
    * *Look for:* the order stays confirmed, and the notification is logged or retried separately.
12. We want to add a dine-in order type. Which existing files did you touch?
    * *Look for:* a new order class, and an honest account of whether the factories had to change as well.

## 10. Common Mistakes

* The app class holds the restaurants, creates orders, takes payments and sends notifications itself.
* The one-restaurant rule is checked in `main()` or the app class, so the cart can still be misused.
* The order keeps a reference to the cart's own item list, so it becomes empty when the cart is cleared.
* The cart is emptied or the notification is sent before the payment result is known.
* Order types are told apart with a string or enum and an `if-else` chain.
* Singletons are used everywhere without a reason the candidate can explain.

## 11. Evaluation Rubric

Score each area from 0 to 2: **0** = missing, **1** = partly done, **2** = done well and explained.

| Area | What a score of 2 looks like | Score |
|---|---|---|
| Requirements | Asks useful questions, states assumptions and explains the main flow | /2 |
| Responsibilities | Models, managers, payment, order creation and notification are separate | /2 |
| Extensibility | A new payment method needs only a new class, and new order types or channels need few changes | /2 |
| Patterns | Each pattern solves a real problem, and the candidate can say which | /2 |
| Class diagram | Relationships are correct and match the code | /2 |
| Working code | Compiles and handles every case in section 6 | /2 |
| Trade-offs | Explains the downsides of their own choices | /2 |

**Result out of 14:** 12–14 strong hire, 9–11 hire, 6–8 borderline, 0–5 needs more practice.

## 12. Self-Check

- [ ] `User`, `Restaurant`, `MenuItem`, `Cart` and `Order` each have one clear responsibility.
- [ ] The cart itself enforces the one-restaurant rule.
- [ ] Payment is an abstraction passed in at checkout, with no type checks.
- [ ] Order creation is separate from checkout, and there is no subclass for every combination of type and time.
- [ ] There is one shared source of restaurants and orders, and I can defend how I did it.
- [ ] The client uses a single entry point for the whole flow.
- [ ] The cart is emptied only after payment succeeds, and the order keeps its items afterwards.
- [ ] The class diagram matches the code.
