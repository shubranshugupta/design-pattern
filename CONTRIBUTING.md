# Contribution Guidelines

Thank you for your interest in contributing to our project! We appreciate your effort and to ensure that your contributions are integrated smoothly, we request you to follow these guidelines.

## Project Structure

The project is structured as follows:

1. Each type of design pattern has its own directory (e.g., creational, structural, behavioural).
2. Inside each directory, there are subdirectories for each design pattern.
3. Each design pattern directory contains the following files:
    - `README.md`: A detailed explanation of the design pattern, including the problem it solves, the solution it provides, its applicability, how to implement it, and its pros and cons.
    - `src/`: The source code for the design pattern, including all classes and interfaces.
    - `image/`: Any images or diagrams related to the design pattern.
4. The `que` directory contains low-level design (LLD) questions and their solutions. Each question has its own subdirectory.

## Adding a Design Pattern

1. Create a directory for the pattern inside `creational`, `structural`, or `behavioural`. Use lowercase names with underscores, such as `factory_method`.
2. Add the source code in `src/`, with a `MainClass.java` that demonstrates the pattern.
3. Add the images in `image/`.
4. Add a `README.md` with the sections listed in [README Files](#readme-files).
5. Add the pattern to the `README.md` file of its category.

## Adding a Design Question

1. Create a directory for the question inside `que`. Use lowercase names with underscores, such as `parking_lot`.
2. Add the problem statement as a separate Markdown file, including the requirements.
3. Add the solution in `src/`, with a `MainClass.java` that demonstrates it.
4. Add the class diagram in `img/`.
5. Add a `README.md` that explains the solution, including its features, class diagram, main classes, how to run it, and its trade-offs.
6. Add the question to [que/README.md](./que/README.md) with a short description and a link.

## README Files

Each design pattern directory contains a `README.md` file that explains the design pattern in detail. The README file should include the following sections:

1. **Explanation**: A detailed explanation of the design pattern.
2. **Image**: An image or diagram that illustrates the design pattern.
3. **Problem**: A description of the problem the design pattern solves.
4. **Solution**: An explanation of how the design pattern solves the problem.
5. **UML Class Diagram**: A UML class diagram of the design pattern, as an image or a Mermaid diagram.
6. **Applicability**: When to use the design pattern.
7. **How to Implement**: Steps to implement the design pattern.
8. **Pros and Cons**: The advantages and disadvantages of the design pattern.

Each type of design pattern (creational, structural, behavioural) has its own `README.md` file that lists the design patterns in that category. This file should include links to the individual design pattern directories.

## Code Guidelines

- Write the examples in Java, and make sure they work with JDK 8 or later.
- Keep each example small and focused on the pattern or question it explains.
- Use clear class and method names, and group related classes into packages.
- Follow the [design principles](./README.md#design-principles) and [best practices](./README.md#best-practices) in the main README.
- Do not commit compiled files or generated output.

To check that an example compiles and runs, use these commands from its `src` directory:

```shell
javac -d ../bin MainClass.java
java -cp ../bin MainClass
```

With JDK 8, create the `bin` directory first if it does not exist.

## Pull Requests

Before submitting a pull request, please ensure that your code follows the project's coding style and that the example compiles and runs. Include a description of what your changes do and how they improve the project.

## Issues

Feel free to submit issues regarding bugs or suggestions for improvements. Please include a detailed description and screenshots (if applicable).

Thank you again for your contributions. We look forward to seeing your amazing work!

## License

By contributing, you agree that your contributions will be licensed under the project's [MIT license](./LICENSE).
