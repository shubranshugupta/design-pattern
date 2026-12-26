# Strategy Design Pattern

The Strategy Design Pattern is a behavioral design pattern that defines a family of algorithms, puts each of them in a separate class, and makes their objects interchangeable. It lets the algorithm vary independently from the clients that use it, so the algorithm can be selected or changed at runtime.

<p align="center">
    <img src="./image/strategy.png" height=300 alt="Strategy Design Pattern"></img>
</p>

## ☹️ Problem

Imagine you're developing a navigation application. The first version only builds routes for cars. Later you add walking routes, and then bicycle routes. If every routing algorithm lives in the `Navigator` class, the class grows with each new option and fills up with conditional statements. Any change to one algorithm risks breaking the others. How can you add new routing algorithms, and switch between them at runtime, without changing the `Navigator` class?

## 😀 Solution

The Strategy Design Pattern provides a solution to this problem. You can create a `RouteStrategy` interface that declares a method for building a route, and move each routing algorithm into its own class that implements this interface. The context class (Navigator) holds a reference to a strategy object and delegates the work to it, without knowing which algorithm is being used. In the context of our navigation application:

1. **Strategy Interface (`RouteStrategy`)**: This is an interface that declares the `buildRoute()` method, which is common to all routing algorithms.
2. **Concrete Strategies (`CarStrategy`, `BicycleStrategy`, `WalkingStrategy`)**: These are concrete classes that implement the `RouteStrategy` interface. Each one provides its own implementation of `buildRoute()`.
3. **Context (`Navigator`)**: This class holds a reference to a `RouteStrategy` object and delegates route building to it. It also provides the `setStrategy()` method, which replaces the strategy at runtime.
4. **Client (`MainClass`)**: This class creates a concrete strategy and passes it to the context. It can change the strategy at any time by calling `setStrategy()`.

This way, you can add a new routing algorithm by creating a new class, without changing the `Navigator` class or the existing strategies. For example, you can create a `Navigator` object with a `CarStrategy` and later switch it to a `WalkingStrategy`. You can find the implementation of this example in the [code snippet](./src). Below is the UML class diagram of the Strategy design pattern.

<p align="center">
    <img src="./image/uml_diagram.jpg" height=300 alt="uml diagram"></img>
</p>

### Strategy vs State

The [State pattern](../state) has a similar structure, but a different intent. In the Strategy pattern, the client usually chooses the algorithm, and the strategies don't know about each other. In the State pattern, the behavior depends on the current state of the object, and the states can trigger a transition from one to another.

## 💡 Applicability

Use the Strategy pattern when:

1. You want to use different variants of an algorithm within an object and switch between them at runtime.
2. You have many similar classes that differ only in the way they perform some behavior.
3. You want to isolate the business logic of a class from the implementation details of its algorithms.
4. A class has a large conditional statement that selects between different variants of the same algorithm.

## 📝 How to Implement

To implement the Strategy Design Pattern, you can follow these steps:

1. Identify the algorithm in the context class that changes frequently or has multiple variants.
2. Create a strategy interface that declares a method common to all variants of the algorithm.
3. Move each variant into its own concrete class that implements the strategy interface.
4. Add a field to the context class that stores a reference to a strategy object, and provide a constructor or setter to set it.
5. Make the context class delegate the work to the strategy object through the interface only.
6. The client code should create the appropriate concrete strategy and pass it to the context.

## ⚖️ Pros and Cons

### Pros

- Allows you to change the algorithm used by an object at runtime.
- Isolates the implementation details of an algorithm from the code that uses it.
- Follows the Open/Closed Principle, as you can add new strategies without changing the context.
- Replaces inheritance with composition.
- Makes each algorithm easier to test on its own.

### Cons

- Increases the number of classes in the application.
- Can be unnecessary if you only have a few algorithms that rarely change.
- Clients must be aware of the differences between strategies to select the right one.
- All strategies share the same interface, so some of them may receive parameters that they don't need.
