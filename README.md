# Design Patterns

## Introduction

Design patterns are reusable solutions to common software design problems. They provide proven approaches to solving specific design challenges, making software development more efficient and maintainable. By using design patterns, developers can avoid hard-to-find bugs and improve the readability of their code. This repository contains examples of various design patterns implemented in Java.

## History

Design patterns were first introduced by the "Gang of Four" (Erich Gamma, Richard Helm, Ralph Johnson, and John Vlissides) in their book "Design Patterns: Elements of Reusable Object-Oriented Software" published in 1994. The book introduced 23 classic design patterns that have since become widely used in software development. These patterns have been adopted by developers across various programming languages and paradigms.

## Why should you use Design Patterns?

Design patterns offer several benefits to software developers and organizations:

1. **Reusability**: Design patterns provide reusable solutions to common design problems, allowing developers to leverage existing solutions rather than reinventing the wheel.
2. **Scalability**: Design patterns help create scalable software architectures that can adapt to changing requirements and evolving technologies.
3. **Maintainability**: Design patterns promote clean, modular, and maintainable code by separating concerns and enforcing best practices.
4. **Performance**: Design patterns can improve performance by optimizing code structure and reducing redundant logic.
5. **Collaboration**: Design patterns provide a common language and framework for developers to communicate and collaborate effectively on software projects.
6. **Quality**: Design patterns help ensure high-quality software by promoting best practices, reducing bugs, and improving code readability.
7. **Consistency**: Design patterns promote consistency in software design by providing standard solutions to common problems, making codebases more uniform and easier to maintain.
8. **Flexibility**: Design patterns make software architectures more flexible and adaptable to changing requirements, enabling developers to evolve their designs over time.
9. **Innovation**: Design patterns encourage innovation by providing a foundation for developers to build upon and extend existing solutions in creative ways.

## Design Principles

Design principles are general guidelines for writing clean and maintainable code. Design patterns are proven solutions that often apply these principles. The most common ones are:

1. **SOLID**: Five principles of object-oriented design that make code easier to understand, extend, and test.
    - **Single Responsibility Principle (SRP)**: A class should have only one reason to change. For example, a class that builds a report should not also save it to a file.
    - **Open/Closed Principle (OCP)**: Classes should be open for extension but closed for modification. For example, in the [Strategy](./behavioural/strategy) pattern, you add a new algorithm by creating a new class, without changing the existing ones.
    - **Liskov Substitution Principle (LSP)**: Objects of a subclass should be able to replace objects of the parent class without breaking the program. For example, if `Bird` has a `fly()` method, a `Penguin` subclass that throws an exception from it breaks this principle.
    - **Interface Segregation Principle (ISP)**: A class should not be forced to implement methods it does not use. For example, separate `Printer` and `Scanner` interfaces are better than one large `Machine` interface.
    - **Dependency Inversion Principle (DIP)**: High-level classes should depend on abstractions, not on concrete classes. For example, a service should depend on a `Database` interface instead of a `MySQLDatabase` class.

2. **DRY (Don't Repeat Yourself)**: Each piece of knowledge or logic should exist in only one place. If the same tax calculation is copied into three classes, every change must be made three times, and missing one causes a bug. Move it into one shared method instead. Avoid merging code that only looks similar but changes for different reasons.

3. **KISS (Keep It Simple, Stupid)**: Prefer the simplest solution that solves the problem. Simple code is easier to read, test, and debug. For example, don't use a design pattern where a short `if` statement is enough.

4. **YAGNI (You Aren't Gonna Need It)**: Don't add functionality until it is actually needed. For example, don't build support for multiple databases when the application uses only one. Unused code still has to be tested and maintained.

## Types of Design Patterns

Design patterns can be categorized into three main types:

1. [**Creational Patterns**](./creational): These patterns focus on object creation mechanisms, providing flexible ways to create objects while hiding the creation logic. Examples include Singleton, Factory Method, Abstract Factory, and Builder patterns.

2. [**Structural Patterns**](./structural): These patterns deal with the composition of classes and objects, providing ways to form larger structures while keeping them flexible and efficient. Examples include Adapter, Decorator, and Composite patterns.

3. [**Behavioral Patterns**](./behavioural): These patterns focus on the interaction between objects, defining communication patterns and responsibilities. Examples include Observer, State, and Command patterns.

## Design Questions and Solutions

[**Design Questions**](./que): These questions focus on low-level design (LLD) problems, applying design principles and patterns to build complete solutions in Java. Each question has its own folder with the problem statement and its solution.

## Usage

To effectively use design patterns, it's important to understand their purpose and when to apply them. Each pattern has its own use cases and benefits, so it's crucial to choose the right pattern for the specific problem you're trying to solve.

## Best Practices

Follow these practices to get the most out of design patterns:

1. **Start with the problem**: Understand the problem first, then look for a pattern that fits it. Don't pick a pattern and search for a place to use it.
2. **Avoid overengineering**: Every pattern adds classes and indirection. Use one only when its benefits are worth the extra complexity.
3. **Refactor towards patterns**: Start with simple code and introduce a pattern when a real need appears, such as repeated conditionals or duplicated logic.
4. **Prefer composition over inheritance**: Combining small objects is usually more flexible than building deep class hierarchies.
5. **Program to an interface**: Depend on interfaces instead of concrete classes, so implementations can be replaced easily.
6. **Encapsulate what varies**: Separate the parts of the code that change often from the parts that stay the same.
7. **Use clear names**: Include the pattern name in a class name when it helps the reader, such as `CarStrategy` or `ShapeFactory`.
8. **Know the trade-offs**: Read the pros and cons of a pattern before using it, and compare it with similar patterns.
9. **Write tests**: Test each class on its own, so you can change or replace it with confidence.

## Running the Examples

You need a Java Development Kit (JDK) 8 or later. Each pattern is a standalone example with a `MainClass` in its `src` directory. Compile and run it from that directory, for example:

```shell
cd structural/decorator/src
javac -d ../bin MainClass.java
java -cp ../bin MainClass
```

With JDK 8, create the `bin` directory first if it does not exist. The [Command](./behavioural/command) example opens a window, so it needs a graphical desktop.

## Resources

Here are some recommended resources to learn more about design patterns:

- [Design Patterns: Elements of Reusable Object-Oriented Software](https://www.amazon.com/Design-Patterns-Elements-Reusable-Object-Oriented/dp/0201633612) by Erich Gamma, Richard Helm, Ralph Johnson, and John Vlissides
- [Head First Design Patterns](https://www.amazon.com/Head-First-Design-Patterns-Brain-Friendly/dp/0596007124) by Eric Freeman, Elisabeth Robson, Bert Bates, and Kathy Sierra
- [Refactoring Guru](https://refactoring.guru/design-patterns) - A website with detailed explanations and examples of design patterns

## License

This project is licensed under the [MIT License](LICENSE).
