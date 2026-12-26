# Document Editor (Mini Google Docs)

A low-level design of a simplified Google Docs, written in Java. You can build a document from different kinds of elements, render it to text, and save it to a storage backend. The design focuses on the SOLID principles, so new element types and storage options can be added without changing existing classes.

The full problem statement is in [design_a_document_editor_google_docs.md](./design_a_document_editor_google_docs.md).

## ✅ Features

- Add text, images, new lines and tabs to a document
- Render the whole document, in order, as a string
- Save the rendered document through a replaceable storage backend

Real-time collaboration, authentication, rich-text styling and a user interface are out of scope.

## 📐 Class Diagram

<p align="center">
    <img src="./img/class_diagram.png" alt="Class diagram of the document editor"></img>
</p>

`MainClass` is the client that creates and connects these objects. It is left out of the diagram to keep it readable.

## 🧩 Classes

| Class | Responsibility |
|---|---|
| [`DocumentEditor`](./src/DocumentEditor.java) | Entry point for the client. Coordinates the document, renderer and storage |
| [`Document`](./src/Document.java) | Holds the ordered list of elements and exposes it as read-only |
| [`DocumentRenderer`](./src/DocumentRenderer.java) | Joins the output of every element into one string |
| [`DocumentElement`](./src/elements/DocumentElement.java) | Interface for anything that can appear in a document |
| [`TextElement`](./src/elements/TextElement.java), [`ImageElement`](./src/elements/ImageElement.java), [`NewLineElement`](./src/elements/NewLineElement.java), [`TabElement`](./src/elements/TabElement.java) | Concrete elements. Each one knows how to render itself |
| [`Persistant`](./src/persistant/Persistant.java) | Interface for saving a rendered document |
| [`FilePersistant`](./src/persistant/FilePersistant.java) | Saves to a local file |
| [`MysqlPersistant`](./src/persistant/MysqlPersistant.java) | Placeholder that only prints what it would save. It does not connect to a database yet |

## 🧱 SOLID Principles

- **Single Responsibility**: storing elements, rendering and saving are handled by separate classes.
- **Open/Closed**: a new element or storage option is a new class. `DocumentEditor` does not change.
- **Liskov Substitution**: any `DocumentElement` or `Persistant` can replace another without type checks.
- **Interface Segregation**: both interfaces have a single method, so no class implements something it does not need.
- **Dependency Inversion**: `DocumentEditor` depends on the `Persistant` and `DocumentElement` interfaces, and its collaborators are passed in through the constructor.

## 🔌 Extending the Design

To add an element, implement `DocumentElement`:

```java
package elements;

public class VideoElement implements DocumentElement {
    private String videoPath;

    public VideoElement(String videoPath) {
        this.videoPath = videoPath;
    }

    @Override
    public String render() {
        return "[Video](" + videoPath + ")";
    }
}
```

Then pass it to the editor:

```java
editor.addElement(new VideoElement("demo.mp4"));
```

To add a storage option such as cloud storage, implement `Persistant` and pass the new class to the `DocumentEditor` constructor.

## ▶️ Running the Example

You need a Java Development Kit (JDK) 8 or later. From this directory:

```shell
cd src
javac -d ../bin MainClass.java
java -cp ../bin MainClass
```

With JDK 8, create the `bin` directory first if it does not exist.

The program prints `Document saved successfully.` and writes `output.txt` to the directory you run it from:

```text
Hello, World!!
![Image](image1.png)
	This is a sample document.
```

## ⚖️ Trade-offs

- **Each element renders itself.** This makes new elements easy to add, but supporting a second output format, such as HTML alongside Markdown, would mean changing every element.
- **`Persistant.save()` throws `IOException`.** This suits files, but a database implementation would have to wrap its own exceptions.
- **Every render starts from scratch.** `renderDocument()` does not cache its result, which is simple but repeats work when nothing has changed.
