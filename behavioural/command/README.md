# Command Design Pattern

The Command Design Pattern is a behavioral design pattern that encapsulates a request as an object, thereby letting you parameterize clients with queues, requests, or operations. It allows you to decouple the sender and receiver of a request based on the type of request. Because each request is an object, it can be stored in a history and undone later.

<p align="center">
    <img src="./image/command.png" height=300 alt="Command Design Pattern"></img>
</p>

## ☹️ Problem

Imagine you're developing a text editor. The editor needs to provide multi-level undo functionality. Each operation performed on the text (like insert, delete, replace) can be undone. How can you implement this in a way that allows adding new types of operations easily and ensures that undo always results in a consistent state of the document?

## 😀 Solution

The Command Design Pattern provides a solution to this problem. You can create an abstract `Command` class that declares a method for executing an operation and provides a way to undo it. Each operation is implemented as a separate `Command` class such as `InsertCommand`, `DeleteCommand`, `ReplaceCommand`, `ClearCommand`, etc. Each command saves a backup of the text before it executes, so that it can be undone. The text editor has an `Editor` class that keeps track of the document state and executes commands. When an operation is performed, a command object representing the operation is created and executed, and then added to the history. When the user undoes an operation, the editor takes the most recent command from the history and calls its undo method. This way, each operation can be easily undone, and you can add new types of operations by creating new `Command` classes. The state of the document remains consistent, as undoing a `Command` restores the text from before it was executed. In the context of our text editor:

1. **Abstract Command (`Command`)**: This is an abstract class that declares the `execute()` method and implements `backup()` and `undo()`. The concrete command classes extend this class.
2. **Concrete Commands (`InsertCommand`, `DeleteCommand`, `ReplaceCommand`, `ClearCommand`)**: These are concrete classes that extend the `Command` class. Each one provides its own implementation of the `execute()` method and inherits `undo()`.
3. **Receiver (`Editor`)**: This class keeps track of the document state and executes commands. It creates command objects representing operations and executes them. It also keeps track of the command history.
4. **Client (`MainClass`)**: This class creates the `Editor` and starts it. The editor then creates and executes commands when the user clicks its buttons.

This way, you can define a series of commands that represent different types of operations and execute them to perform operations on the document. You can easily undo operations by calling the `undo()` method on the command objects. You can find the implementation of this example in the [code snippet](./src). Below is the UML class diagram of the Command Design Pattern.

```mermaid
classDiagram
    class Command {
        <<abstract>>
        #Editor editor
        -String backup
        +backup() void
        +execute()* boolean
        +undo() void
    }
    class CommandHistory {
        -Stack~Command~ history
        +push(Command c) void
        +pop() Command
        +isEmpty() boolean
    }
    class Editor {
        +JTextArea textArea
        -CommandHistory history
        +init() void
    }
    Command <|-- InsertCommand
    Command <|-- DeleteCommand
    Command <|-- ReplaceCommand
    Command <|-- ClearCommand
    Command --> Editor
    Editor --> CommandHistory
    CommandHistory o-- Command
    Editor ..> Command : creates
    MainClass ..> Editor : uses
```

## 💡 Applicability

Use the Command pattern when:

1. You want to decouple the sender and receiver of a request based on the type of request.
2. You want to parameterize clients with queues, requests, or operations.
3. You want to allow clients to undo and redo operations.

## 📝 How to Implement

To implement the Command Design Pattern, you can follow these steps:

1. Identify the different types of operations that the system needs to perform.
2. Create a `Command` interface that declares methods for executing an operation and undoing it.
3. Create concrete command classes that implement the `Command` interface and provide specific implementations for executing and undoing operations.
4. Create a receiver class that keeps track of the document state and executes commands. It creates command objects representing operations and executes them.
5. The client code should use the receiver object to interact with the command objects. It should create command objects and execute them to perform operations on the document.

## ⚖️ Pros and Cons

### Pros

- Decouples the sender and receiver of a request based on the type of request.
- Allows you to parameterize clients with queues, requests, or operations.
- Enables clients to undo and redo operations.
- Makes it easy to add new types of operations by creating new command classes.

### Cons

- Can introduce a large number of command classes if there are many types of operations.
- Can make the system more complex by introducing additional layers of abstraction.
- Can be less efficient if there are many small operations that need to be executed.
- Can be harder to debug and maintain if the command objects are not implemented correctly.
