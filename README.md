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

## Types of Design Patterns

Design patterns can be categorized into three main types:

1. [**Creational Patterns**](./creational): These patterns focus on object creation mechanisms, providing flexible ways to create objects while hiding the creation logic. Examples include Singleton, Factory Method, and Builder patterns.

2. [**Structural Patterns**](./structural): These patterns deal with the composition of classes and objects, providing ways to form larger structures while keeping them flexible and efficient. Examples include Adapter, Decorator, and Composite patterns.

3. [**Behavioral Patterns**](./behavioural): These patterns focus on the interaction between objects, defining communication patterns and responsibilities. Examples include Observer, State, and Command patterns.

## Design Questions and Solutions

[**Design Questions**](./que): These questions focus on low-level design (LLD) problems, applying design principles and patterns to build complete solutions in Java. Each question has its own folder with the problem statement and its solution.

## Usage

To effectively use design patterns, it's important to understand their purpose and when to apply them. Each pattern has its own use cases and benefits, so it's crucial to choose the right pattern for the specific problem you're trying to solve.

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
