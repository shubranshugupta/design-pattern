# LLD Mock Interview: Design a Document Editor (Mini Google Docs)

* **Reference:** *Build Google Docs | A Real-World LLD Project | Document Editor LLD* (Coder Army – Lecture 7)
* **Target Time:** 45–60 Minutes
* **Focus Areas:** OOP Modeling, Class Relationships (Composition vs. Inheritance), SOLID Principles, Extensibility, and Clean Code

---

## 1. The Main Interview Prompt

> **Interviewer:**
> "Design the Low-Level Design (LLD) of a **Document Editor** (similar to a simplified Google Docs). Users should be able to create a document, add different types of content elements such as text and images, render/display the document, and save it to persistent storage.
>
> Your design should be clean, modular, and easy to extend when new content types or storage mechanisms are introduced in the future. Let's start by clarifying requirements, identifying core entities, drawing a class diagram, and then writing the core classes."

---

## 2. Requirements (Share When Candidate Asks Clarifying Questions)

### Functional Requirements
1. **Add Content Elements:** Users can add different types of elements to a document:
   * Plain **Text**
   * **Images** (e.g., via an image file path)
   * Formatting elements such as **New Lines** and **Tab Spaces**
2. **Render / Display Document:** The system should be able to render the entire document in order (e.g., returning a formatted string or displaying it on screen).
3. **Save / Persist Document:** Users should be able to save the rendered document to a storage backend (e.g., a **local file** or a **database**).
4. **Extensibility:**
   * Adding a new element type (e.g., **Video**, **Table**, **Audio**) should require minimal changes.
   * Adding a new storage option (e.g., **Cloud Storage / S3**, **SQL/NoSQL DB**) should require minimal changes.

### Non-Functional Requirements & Constraints
* **SOLID Compliance:** The design must strictly adhere to all 5 SOLID principles.
* **Scalability of Codebase:** Avoid monolithic "God classes" and `if-else` chains for type checking.
* **Out of Scope (for this round):** Real-time multi-user collaboration (CRDTs/OT), authentication, rich-text styling (bold/italics), and UI/frontend implementation.

---

## 3. Staged Interviewer Follow-Up Questions

Use these questions progressively during the interview to test the candidate's design depth.

### Phase 1: Initial Modeling & Spotting the "Bad Design"
1. *"If you had to write a quick, naive version of this in a single `DocumentEditor` class, what would it look like—and why does that approach break down in production?"*
2. *"What are the core entities (nouns) and responsibilities (verbs) in this system?"*
3. *"How is a Document related to its content elements (Text, Image, etc.)? Is this an **IS-A** or **HAS-A** relationship? Specifically, is it Association, Aggregation, or Composition?"*

### Phase 2: SOLID Principles Deep-Dive
4. **Single Responsibility Principle (SRP):**
   * *"Right now, if your `DocumentEditor` handles storing elements, rendering them, and saving them to a file, how many reasons does it have to change? How would you split these responsibilities?"*
5. **Open/Closed Principle (OCP):**
   * *"Suppose tomorrow our product team wants to support a `VideoElement` or a `TableElement`. Will you need to modify any existing classes or `if-else` blocks in your design? Why or why not?"*
6. **Liskov Substitution Principle (LSP):**
   * *"Can any concrete element (like `TextElement` or `ImageElement`) be substituted wherever a generic element is expected without breaking the rendering logic?"*
7. **Interface Segregation Principle (ISP):**
   * *"Are your base classes/interfaces lean and focused, or are any subclasses forced to implement methods they don't need?"*
8. **Dependency Inversion Principle (DIP):**
   * *"Your editor needs to save the document. If you instantiate `FileStorage` directly inside `DocumentEditor`, what happens when we switch to `DBStorage`? How do you decouple high-level modules from low-level storage details?"*

### Phase 3: Extensibility & Design Trade-offs
9. *"How would you avoid re-rendering the entire document from scratch every time `renderDocument()` is called if nothing in the document has changed?"*
10. *"Should rendering logic live inside the `Document` class, inside each element, or in a separate `DocumentRenderer` class? Walk me through the trade-offs."*
11. *"Suppose we want to add a `CloudStorage` backend next week. Show me exactly what new code you would write and which existing files (if any) you would touch."*

### Phase 4: Deliverables
12. **UML Class Diagram:** *"Draw the Class Diagram showing all classes, abstract classes/interfaces, key methods, and exact relationship arrows (inheritance, realization, composition, dependency)."*
13. **Code Implementation:** *"Write the working, compilable classes (in Java, C++, or your preferred OOP language) along with a `main()` client method demonstrating creating a document, adding text, newlines, tabs, and an image, rendering it, and saving it."*

---

## 4. Self-Evaluation / Interviewer Checklist

After completing your design, check your solution against these criteria:

- [ ] **No God Class:** Content storage, editing orchestration, rendering, and persistence are separated into distinct classes.
- [ ] **Polymorphic Elements:** Text, Image, NewLine, and Tab elements share a common abstraction (e.g., `DocumentElement`) with a `render()` contract—zero `if (type == "image")` checks.
- [ ] **Decoupled Persistence:** Storage is abstracted behind an interface/abstract class (e.g., `Persistence`) injected into the editor (Dependency Injection), with concrete implementations like `FileStorage` and `DBStorage`.
- [ ] **Clean Relationships:** `Document` composes a list of `DocumentElement`s; `DocumentEditor` delegates storage to `Persistence` and content management to `Document`.
- [ ] **Extensible by Default:** Adding `VideoElement` or `CloudStorage` requires only adding a new class without modifying existing logic.