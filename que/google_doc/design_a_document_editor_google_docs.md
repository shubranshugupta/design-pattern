# LLD Mock Interview: Design a Document Editor (Mini Google Docs)

* **Difficulty:** Easy to Medium
* **Target Time:** 60 minutes
* **Focus Areas:** OOP modeling, class relationships, SOLID principles, extensibility, clean code
* **Reference:** *Build Google Docs | A Real-World LLD Project | Document Editor LLD* (Coder Army – Lecture 7)

> **How to use this file:** If you are practising, read only **Part A** and attempt the problem first. **Part B** is for the interviewer and gives away parts of the solution.

---

# Part A: For the Candidate

## 1. Problem Statement

Design and implement the core classes of a simple **document editor**, similar to a very small Google Docs.

A user builds a document by adding pieces of content one after another. The editor can show the finished document as text and save it so that it is not lost when the program ends.

The product is at an early stage. The team expects to add **new kinds of content** and **new places to save documents** regularly, so your design should make both easy.

## 2. Functional Requirements

1. **Add content.** A user can add these to the end of a document:
   * Text
   * An image, given its file path
   * A new line
   * A tab space
2. **Render.** The editor returns the whole document as a single string, with content in the order it was added.
3. **Save.** The editor saves the rendered document. Support a local file now. A database will follow, and a stub that prints a message is enough for it.

### Rendering rules

| Content | Rendered as |
|---|---|
| Text | The text itself, unchanged |
| Image | `![Image](<path>)` |
| New line | A line break |
| Tab space | A tab character |

## 3. Design Constraints

* Adding a new kind of content, such as a video or table, must not require changes to existing classes.
* Adding a new storage option, such as cloud storage, must not require changes to existing classes. Only the client code that selects it may change.
* Do not use `if-else` or `switch` chains to check content or storage types.
* You should be able to test the editor without writing to a real file or database.

## 4. Out of Scope

Real-time collaboration, authentication, rich-text styling (bold, italics), editing or deleting existing content, reopening saved documents, and any user interface.

## 5. Example

A client adds the following, in order:

1. Text: `Hello, World!!`
2. New line
3. Image: `image1.png`
4. New line
5. Tab space
6. Text: `This is a sample document.`

Rendering returns the following, and saving writes the same content to the file:

```text
Hello, World!!
![Image](image1.png)
	This is a sample document.
```

## 6. Expected Behaviour

Your solution should handle these cases:

| Case | Expected result |
|---|---|
| Render an empty document | An empty string, with no error |
| Render the same document twice | The same output both times |
| Render, then save | The file contains the document exactly once |
| Add content after rendering | The next render includes the new content |
| Use two editors with separate documents | Content from one never appears in the other |
| Saving fails | The caller finds out; the error is not silently ignored |

## 7. Deliverables

1. A short list of **clarifying questions and assumptions**.
2. A **class diagram** showing classes, interfaces, key methods and relationships.
3. **Working code** in Java, or another object-oriented language.
4. A **`main()` method** that builds, renders and saves the example above.

### Suggested timing

| Time | Activity |
|---|---|
| 0–5 min | Clarify requirements |
| 5–20 min | Identify classes and draw the diagram |
| 20–45 min | Write the code |
| 45–60 min | Follow-up questions |

---

# Part B: For the Interviewer

**Spoilers below.** Stop here if you have not attempted the problem yet.

## 8. Answers to Likely Clarifying Questions

Share these only when the candidate asks.

| Question | Answer |
|---|---|
| Can content be inserted in the middle, edited or removed? | Not now. Content is only added to the end |
| Should an image be loaded or checked? | No. Store only the path |
| Is there more than one output format? | One for now. Others may come later |
| Do we save the content objects or the rendered text? | The rendered text |
| What happens if the file already exists? | Overwrite it |
| Will several threads use the same document? | No |

## 9. Follow-Up Questions

Ask one or two from each level, based on how the candidate is doing.

### Level 1: Modeling

1. Imagine everything were written in one `DocumentEditor` class. What would go wrong as the product grows?
   * *Look for:* many reasons to change, growing type checks, and code that is hard to test.
2. Is the relationship between a document and its content association, aggregation or composition?
   * *Look for:* a reasoned answer. Composition fits conceptually because the document owns its content. Aggregation can be argued when the content is created outside and passed in.

### Level 2: SOLID

3. **SRP:** For each of your classes, what would cause it to change?
4. **OCP:** Add a video element now. Which existing files did you touch?
   * *Look for:* only the client code. Watch for editors with one method per type, such as `addText()` and `addImage()`, which must change for every new type.
5. **LSP:** One storage class throws an error the others never throw. Is that a problem for the caller?
   * *Look for:* the interface should define which errors a caller must expect.
6. **ISP:** We need to load documents too. Would you add `load()` to the storage interface?
   * *Look for:* the effect on save-only storage, and possibly a separate interface.
7. **DIP:** How would you test saving without touching the disk?
   * *Look for:* a fake storage object passed in through the constructor.

### Level 3: Trade-offs and changing requirements

8. We now need HTML output as well as Markdown. What changes in your design?
   * *Look for:* if each element renders itself, every element changes. The alternative is to move the formatting out, for example with a Visitor, which makes new formats easy but new element types harder.
9. How would you avoid rendering again when nothing has changed?
   * *Look for:* caching the result and clearing it on every change. A strong candidate notices that elements with setters can change without the document knowing.
10. Users want to reopen and edit a saved document. Is saving the rendered text enough?
    * *Look for:* rendered text loses the structure, so the elements themselves must be stored in a structured form.
11. How would you add undo and redo?
    * *Look for:* a history of reversible actions (Command) or saved states (Memento), and the memory cost of each.
12. What happens if a client gets the list of elements and changes it directly?
    * *Look for:* a read-only view or a copy.

## 10. Common Mistakes

* The editor stores content, renders it and writes the file itself.
* The editor creates its storage object with `new`, so it cannot be replaced.
* The renderer keeps its output buffer as a field, so a second render repeats the content.
* The document returns its internal list, so any code can change it.
* Interfaces are added everywhere without a reason the candidate can explain.

## 11. Evaluation Rubric

Score each area from 0 to 2: **0** = missing, **1** = partly done, **2** = done well and explained.

| Area | What a score of 2 looks like | Score |
|---|---|---|
| Requirements | Asks useful questions and states assumptions | /2 |
| Responsibilities | Content, rendering, storage and coordination are separate | /2 |
| Extensibility | New content and storage types need only new classes | /2 |
| Dependencies | Storage is an abstraction passed in from outside | /2 |
| Class diagram | Relationships are correct and match the code | /2 |
| Working code | Compiles and handles every case in section 6 | /2 |
| Trade-offs | Explains the downsides of their own choices | /2 |

**Result out of 14:** 12–14 strong hire, 9–11 hire, 6–8 borderline, 0–5 needs more practice.

## 12. Self-Check

- [ ] No single class handles content, rendering and storage together.
- [ ] All content types share one abstraction, with no type checks.
- [ ] Storage is an abstraction passed into the editor.
- [ ] A new content or storage type needs only a new class, plus the client code that uses it.
- [ ] Rendering twice gives the same result.
- [ ] A document's content cannot be changed from outside without going through the document.
- [ ] The class diagram matches the code.
