# LLD Mock Interview: Design a Notification Engine

* **Difficulty:** Medium
* **Target Time:** 60 minutes
* **Focus Areas:** OOP modeling, event-driven design, loose coupling, design patterns, extensibility
* **Reference:** *Build Your Own Notification Engine | System Design* (Coder Army – Lecture 14)

> **How to use this file:** If you are practising, read only **Part A** and attempt the problem first. **Part B** is for the interviewer and gives away parts of the solution.

---

# Part A: For the Candidate

## 1. Problem Statement

Design and implement the core classes of a **notification engine** that other parts of an application can use to send messages.

A client creates a notification, optionally adds extras such as a timestamp or a signature, and sends it. The engine logs the notification straight away and delivers it through every configured channel, such as email, SMS and pop-up.

The team expects to add **new content extras**, **new delivery channels** and **new reactions to a notification** regularly, so your design should make all three easy.

## 2. Functional Requirements

1. **Create.** A client can create a simple text notification.
2. **Add extras.** A client can add these to any notification at runtime, in any combination and any order:
   * A timestamp
   * A signature
3. **Send.** A client sends a notification through one central service.
4. **Log.** Every notification is logged as soon as it is sent. Printing it to the console is enough.
5. **Deliver.** Every notification goes out through all configured channels. Support email, SMS and pop-up. A stub that prints a message is enough for each.
6. **React.** Other independent parts of the system, such as analytics or auditing, can be plugged in to react to every notification.
7. **History.** The service keeps a record of all notifications sent, in order.

### Content rules

| Content | Effect on the text |
|---|---|
| Simple text | The text itself, unchanged |
| Timestamp | Adds a new line with the date and time, such as `[2026-01-15 10:30]` |
| Signature | Adds a new line with the given signature, such as `- Customer Care` |

Extras appear in the order they were added.

## 3. Design Constraints

* Adding a new extra, such as encryption or HTML formatting, must not require changes to existing classes, or a new class for every combination of extras.
* Adding a new channel, such as WhatsApp or Slack, must not require changes to existing classes. Only the client code that sets it up may change.
* Adding a new reaction, such as an analytics tracker, must not require changes to the code that sends notifications.
* Do not use `if-else` or `switch` chains to check channel or content types.
* Logging and delivery must not depend on each other, and you should be able to test each one on its own.

## 4. Out of Scope

Message queues (Kafka, RabbitMQ), retries and dead-letter queues, user preferences, rate limiting, real email or SMS providers, databases, concurrency, and any user interface.

## 5. Example

A client sets up logging and three channels: email to `asha@example.com`, SMS to `+91 00000 00000`, and pop-up. It then does the following:

1. Creates a notification with the text `Your order has been shipped!`
2. Adds a timestamp
3. Adds the signature `Customer Care`
4. Sends it

The program prints something like this. The exact wording is up to you:

```text
[LOG] New notification:
Your order has been shipped!
[2026-01-15 10:30]
- Customer Care

[EMAIL] To asha@example.com:
Your order has been shipped!
[2026-01-15 10:30]
- Customer Care

[SMS] To +91 00000 00000:
Your order has been shipped!
[2026-01-15 10:30]
- Customer Care

[POP-UP]
Your order has been shipped!
[2026-01-15 10:30]
- Customer Care
```

## 6. Expected Behaviour

Your solution should handle these cases:

| Case | Expected result |
|---|---|
| Send a notification with no extras | The plain text is logged and delivered |
| Add the signature before the timestamp | The signature appears first in the text |
| Read the same notification twice | The same text both times, including the timestamp |
| Send with no channels configured | The notification is still logged and recorded, with no error |
| Send two notifications | Each is logged once and delivered once per channel, and the history holds both in order |
| One channel fails | The other channels still deliver, and the failure is not silently ignored |
| Remove a reaction, then send again | The removed reaction does not run, and the others still do |

## 7. Deliverables

1. A short list of **clarifying questions and assumptions**.
2. A **walkthrough of the main flow**, from the client sending a notification to it being logged and delivered.
3. A **class diagram** showing classes, interfaces, key methods and relationships, with correct UML arrows.
4. **Working code** in Java, or another object-oriented language.
5. A **`main()` method** that runs the example above.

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
| Can the same extra be added twice? | Yes. It simply appears twice |
| Which time does the timestamp show? | The time it was added to the notification |
| Does every notification go to every channel? | Yes. No per-user or per-message choice for now |
| Where do the email address and phone number come from? | They are given to the channel when it is set up |
| Is sending synchronous? | Yes. Everything runs in one thread |
| Should a failed delivery be retried? | No. Reporting the failure is enough |
| Does the history need to survive a restart? | No. Keeping it in memory is enough |
| Does the order of logging and delivery matter? | No. They are independent |

## 9. Follow-Up Questions

Ask one or two from each level, based on how the candidate is doing.

### Level 1: Modeling

1. What are the distinct responsibilities in this system?
   * *Look for:* building the content, reacting to a new notification, and delivering it are three separate concerns.
2. Walk me through what happens from the moment a client calls `sendNotification()` to the moment the message is logged and sent by email and SMS.
   * *Look for:* the service records the notification and announces it. The logger and the engine each react, and the engine passes the text to every channel.
3. What are the relationships between a timestamp extra and the notification it is added to, and between the engine and its channels?
   * *Look for:* an extra both **is a** notification and **has a** notification. The engine holds a list of channels created outside, so aggregation fits.

### Level 2: Design patterns

4. **Content:** A notification can have a timestamp, a signature, encryption or HTML formatting, in any combination. Why does inheritance fail here?
   * *Look for:* one subclass per combination grows out of control. Wrapping one `INotification` in another, such as `TimestampDecorator` and `SignatureDecorator`, stacks them at runtime (Decorator).
5. **Reactions:** The `Logger` and the `NotificationEngine` both react to a new notification. Tomorrow we add an `AnalyticsObserver`. How does the sending code stay unchanged?
   * *Look for:* an observable that notifies a list of `IObserver` objects without knowing their concrete types (Observer).
6. **Channels:** We will add WhatsApp next week. What changes in `NotificationEngine`?
   * *Look for:* nothing. The engine loops over a list of `INotificationStrategy` objects, such as `EmailStrategy`, `SMSStrategy` and `PopUpStrategy` (Strategy).
7. **Shared state:** Should there be more than one `NotificationService`? How do you guarantee it?
   * *Look for:* Singleton as one answer, along with its costs: hidden dependencies, shared state between tests and thread-safe creation. Creating one instance and passing it in is an equally good answer.

### Level 3: Trade-offs and changing requirements

8. How do your `Logger` and `NotificationEngine` get the text when `update()` is called? Do they depend on a concrete `NotificationObservable`?
   * *Look for:* they depend on an abstraction, or receive the notification as a parameter.
9. Compare push and pull: should `update()` receive the notification, or should the observer fetch it?
   * *Look for:* push keeps observers independent of the source but fixes what they receive. Pull lets each observer take what it needs but ties it to the source.
10. What goes wrong if an observer registers itself in its own constructor, or fetches the Singleton directly?
    * *Look for:* a hidden side effect, an object shared before it is fully built, and an observer that cannot be tested alone. The client should create and register it from outside.
11. One channel throws an error. What happens to the remaining channels and observers?
    * *Look for:* each failure is contained and reported, so one bad channel cannot block the rest.
12. Does the order of the extras ever matter?
    * *Look for:* yes. Encrypting and then signing gives a different result from signing and then encrypting. The client controls the order, so mistakes are possible.
13. Marketing messages should go only by email, and alerts by every channel. What changes in your design?
    * *Look for:* a notification type or target channels, and a separate rule for choosing channels rather than `if-else` in the engine.
14. Sending an email takes two seconds. How do you stop it from blocking the client?
    * *Look for:* sending in the background with a thread pool or queue, and what that means for ordering and error reporting.

## 10. Common Mistakes

* One class builds the text, logs it and sends it to every channel.
* There is a subclass for every combination, such as `TimestampAndSignatureNotification`.
* The timestamp is created every time the text is read, so the log and the email can show different times.
* The logger and the engine depend on the concrete observable or fetch the Singleton themselves.
* The engine picks channels with a string or enum and an `if-else` chain.
* An error in one channel stops the others from sending.
* Patterns are named without a reason the candidate can explain.

## 11. Evaluation Rubric

Score each area from 0 to 2: **0** = missing, **1** = partly done, **2** = done well and explained.

| Area | What a score of 2 looks like | Score |
|---|---|---|
| Requirements | Asks useful questions, states assumptions and explains the main flow | /2 |
| Responsibilities | Content, reactions, delivery and history are separate | /2 |
| Extensibility | New extras, channels and reactions need only new classes | /2 |
| Patterns | Each pattern solves a real problem, and the candidate can say which | /2 |
| Class diagram | Relationships are correct and match the code | /2 |
| Working code | Compiles and handles every case in section 6 | /2 |
| Trade-offs | Explains the downsides of their own choices | /2 |

**Result out of 14:** 12–14 strong hire, 9–11 hire, 6–8 borderline, 0–5 needs more practice.

## 12. Self-Check

- [ ] Extras wrap a notification and can be stacked in any order, with no subclass per combination.
- [ ] The sending code does not know which reactions are registered.
- [ ] The logger and the engine depend on abstractions, or receive the notification through `update()`.
- [ ] The engine loops over a list of channels, with no type checks.
- [ ] The logger and the engine are created and registered from outside, so each can be tested alone.
- [ ] There is one shared service that keeps the history, and I can defend how I did it.
- [ ] A new extra, channel or reaction needs only a new class, plus the client code that uses it.
- [ ] A failing channel does not stop the others.
- [ ] The class diagram matches the code.
