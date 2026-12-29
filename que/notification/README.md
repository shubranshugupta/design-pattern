# Notification Engine

A low-level design of a notification engine, written in Java. Clients build a message, add optional extras such as a timestamp or signature, and send it. Every message is logged and delivered by email, SMS and pop-up. The design uses the Decorator, Observer, Strategy and Singleton patterns, so new extras, channels and reactions can be added without changing existing classes.

The full problem statement is in [design_a_notification_engine.md](./design_a_notification_engine.md).

## ✅ Features

- Create a simple text notification
- Add a timestamp and a signature at runtime, in any combination and order
- Log every notification as soon as it is sent
- Deliver every notification by email, SMS and pop-up
- Add or remove reactions, such as logging, at runtime
- Keep delivering through the other channels when one fails
- Keep a history of all notifications sent

The channels are stubs that print a message. Message queues, retries, user preferences, rate limiting, real providers, databases, concurrency and a user interface are out of scope.

## 📐 Class Diagram

```mermaid
classDiagram
    class NotificationSystem {
        +sendNotification(message)
        +getHistory() List~NotificationMessage~
    }
    class NotificationMessage {
        <<interface>>
        +getMessage() String
    }
    class SimpleNotificationMessage {
        -String message
    }
    class NotificationMessageDecorator {
        <<abstract>>
        +getMessage() String
    }
    class TimestampDecorator {
        -LocalDateTime timestamp
    }
    class SignatureDecorator {
        -String signature
    }
    class Observable {
        <<interface>>
        +addObserver(observer)
        +removeObserver(observer)
        +notifyObservers(message)
    }
    class NotificationObservable
    class Observer {
        <<interface>>
        +update(message)
    }
    class Logger {
        <<singleton>>
        +getInstance()$ Logger
    }
    class NotificationEngine {
        +addStrategy(strategy)
        +removeStrategy(strategy)
    }
    class NotificationStrategy {
        <<interface>>
        +send(message)
    }
    class EmailStrategy {
        -String emailAddress
    }
    class SmsStrategy {
        -String phoneNumber
    }
    class PopUpStrategy {
        -String title
    }

    NotificationSystem --> Observable
    NotificationSystem "1" o-- "*" NotificationMessage : history

    NotificationMessage <|.. SimpleNotificationMessage
    NotificationMessage <|.. NotificationMessageDecorator
    NotificationMessageDecorator o-- "1" NotificationMessage : wraps
    NotificationMessageDecorator <|-- TimestampDecorator
    NotificationMessageDecorator <|-- SignatureDecorator

    Observable <|.. NotificationObservable
    Observable ..> Observer : uses
    NotificationObservable o-- "*" Observer
    Observer <|.. Logger
    Observer <|.. NotificationEngine

    NotificationEngine o-- "*" NotificationStrategy
    NotificationStrategy <|.. EmailStrategy
    NotificationStrategy <|.. SmsStrategy
    NotificationStrategy <|.. PopUpStrategy
```

`MainClass` is the client that creates and connects these objects. It is left out of the diagram to keep it readable.

## 🧩 Classes

| Class | Responsibility |
|---|---|
| [`NotificationSystem`](./src/NotificationSystem.java) | Entry point for sending. Records each notification and passes its text to the observable |
| [`NotificationMessage`](./src/msg/NotificationMessage.java) | Interface for anything that can be sent as a notification |
| [`SimpleNotificationMessage`](./src/msg/impl/SimpleNotificationMessage.java) | A plain text message |
| [`NotificationMessageDecorator`](./src/msg/NotificationMessageDecorator.java) | Abstract class for extras. Wraps another message |
| [`TimestampDecorator`](./src/msg/impl/TimestampDecorator.java), [`SignatureDecorator`](./src/msg/impl/SignatureDecorator.java) | Extras. Each one adds a line to the message it wraps |
| [`Observable`](./src/observer/Observable.java) | Interface for registering observers and notifying them |
| [`NotificationObservable`](./src/observer/impl/NotificationObservable.java) | Keeps the list of observers and passes each notification to all of them |
| [`Observer`](./src/observer/Observer.java) | Interface for anything that reacts to a notification |
| [`Logger`](./src/observer/impl/Logger.java) | Observer that prints every notification to the console |
| [`NotificationEngine`](./src/observer/impl/NotificationEngine.java) | Observer that delivers every notification through all its channels |
| [`NotificationStrategy`](./src/channel/NotificationStrategy.java) | Interface for a delivery channel |
| [`EmailStrategy`](./src/channel/impl/EmailStrategy.java), [`SmsStrategy`](./src/channel/impl/SmsStrategy.java), [`PopUpStrategy`](./src/channel/impl/PopUpStrategy.java) | Channels. All three only print a message |

## 📨 Notification Flow

1. The client creates a message and wraps it in any extras it needs.
2. `NotificationSystem` adds the message to the history and passes its text to the observable.
3. The observable updates every observer, in the order they were added.
4. `Logger` prints the text, and `NotificationEngine` sends it through each channel.

If an observer or a channel throws a `RuntimeException`, the failure is printed to the error output and the rest still run.

## 🎨 Design Patterns

| Pattern | Where | Why |
|---|---|---|
| [Decorator](../../structural/decorator) | `NotificationMessageDecorator` | Extras can be stacked in any order, without a class for every combination |
| [Observer](../../behavioural/observer) | `Observable`, `Observer` | The sending code does not know who reacts to a notification |
| [Strategy](../../behavioural/strategy) | `NotificationStrategy` | The engine works with any channel, without checking its type |
| [Singleton](../../creational/singleton) | `Logger` | The whole program shares one logger |

## 🧱 SOLID Principles

- **Single Responsibility**: message content, logging, delivery and history are handled by separate classes.
- **Open/Closed**: a new extra, channel or reaction is a new class. `NotificationSystem` and `NotificationEngine` do not change.
- **Liskov Substitution**: any `NotificationMessage`, `Observer` or `NotificationStrategy` can replace another without type checks.
- **Interface Segregation**: messages, observers and channels each have a single-method interface, so no class implements something it does not need.
- **Dependency Inversion**: `NotificationSystem` depends on the `Observable` interface, and `NotificationEngine` on `NotificationStrategy`. The concrete objects are passed in.

## 🔌 Extending the Design

To add a channel, implement `NotificationStrategy`:

```java
package channel.impl;

import channel.NotificationStrategy;

public class WhatsAppStrategy implements NotificationStrategy {
    private final String phoneNumber;

    public WhatsAppStrategy(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void send(String message) {
        System.out.println("[WHATSAPP] To " + phoneNumber + ":\n" + message);
    }
}
```

Then add it to the engine:

```java
engine.addStrategy(new WhatsAppStrategy("+91 00000 00000"));
```

To add an extra such as HTML formatting, extend `NotificationMessageDecorator`. To add a reaction such as an analytics tracker, implement `Observer` and pass it to `observable.addObserver()`.

## ▶️ Running the Example

You need a Java Development Kit (JDK) 8 or later. From this directory:

```shell
cd src
javac -d ../bin MainClass.java
java -cp ../bin MainClass
```

With JDK 8, create the `bin` directory first if it does not exist.

The program sends two notifications, one with a timestamp and a signature and one with only a timestamp. Your timestamps will differ:

```text
Logger: Your order has been shipped!
[2026-12-29 17:37]
- Customer Care
[EMAIL] To asha@example.com:
Your order has been shipped!
[2026-12-29 17:37]
- Customer Care
[SMS] To +91 00000 00000:
Your order has been shipped!
[2026-12-29 17:37]
- Customer Care
[Pop-up] Order update:
Your order has been shipped!
[2026-12-29 17:37]
- Customer Care
Logger: Your order has been delivered!
[2026-12-29 17:37]
[EMAIL] To asha@example.com:
Your order has been delivered!
[2026-12-29 17:37]
[SMS] To +91 00000 00000:
Your order has been delivered!
[2026-12-29 17:37]
[Pop-up] Order update:
Your order has been delivered!
[2026-12-29 17:37]
Sent so far: 2
```

## ⚖️ Trade-offs

- **Observers receive only the text.** This keeps the `observer` and `channel` packages independent of `msg`, but an observer cannot see anything else about the notification, such as a priority.
- **Every notification goes to every channel.** This is simple, but sending marketing messages only by email would need a rule for choosing channels.
- **Failures are only printed.** One bad channel cannot block the others, but the client is not told and nothing is retried.
- **The history records what was sent, not what was delivered.** A notification stays in the history even if every channel fails.
- **`Logger` is a singleton.** This gives one shared logger, but it holds no data, so a plain class passed to the observable would work just as well and be easier to replace.
- **Everything runs in one thread.** A slow channel makes the client wait. Sending in the background would fix that, but makes ordering and error handling harder.
