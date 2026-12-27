# Factory Design Patterns

Factory patterns are creational patterns that move object creation out of the code that uses the objects. The client works with an interface and does not need to know which concrete class it receives. There are three common types:

1. [**Simple Factory**](#simple-factory): One class creates the objects, using a parameter to choose the concrete class.
2. [**Factory Method**](#factory-method): A superclass declares a creation method, and its subclasses decide which class to create.
3. [**Abstract Factory**](#abstract-factory): An interface declares creation methods for a family of related objects that are used together.

Factory Method and Abstract Factory are Gang of Four (GoF) design patterns. Simple Factory is a widely used programming idiom, not a GoF pattern.

<p align="center">
    <img src="./image/factory-image.png" height=300 alt="Factory Design Pattern"></img>
</p>

## ☹️ Problem

In a graphics application, we need to create shapes such as circles, squares, and rectangles. If the client code creates them directly with `new Circle()` or `new Square()`, it depends on every concrete class. The creation logic is then repeated across the application, and adding or changing a shape means editing every place that creates one.

The problem grows when shapes come in different styles, such as filled and outlined. The client must then also make sure that it does not mix styles in the same drawing.

## 😀 Solution

All three types solve this problem by giving the creation logic its own place. The examples below use the same shapes, so you can compare the types directly.

### Simple Factory

A single `ShapeFactory` class has a `getShape()` method. It receives a `ShapeType` and uses a `switch` to decide which `Shape` to create. The creation logic is in one place, but adding a new shape means editing `ShapeFactory`, which goes against the Open/Closed Principle.

You can find the implementation of this example in the [code snippet](./simple_factory/src).

```mermaid
classDiagram
    class Shape {
        <<interface>>
        +draw() void
    }
    class ShapeType {
        <<enumeration>>
        CIRCLE
        SQUARE
        RECTANGLE
    }
    class ShapeFactory {
        +getShape(ShapeType type) Shape
    }
    Shape <|.. Circle
    Shape <|.. Rectangle
    Shape <|.. Square
    ShapeFactory ..> ShapeType : uses
    ShapeFactory ..> Circle : creates
    ShapeFactory ..> Rectangle : creates
    ShapeFactory ..> Square : creates
    MainClass ..> ShapeFactory : uses
    MainClass ..> Shape : uses
```

### Factory Method

`ShapeFactory` becomes an abstract class that declares a factory method, `createShape()`. The concrete creators (`CircleFactory`, `RectangleFactory`, `SquareFactory`) extend `ShapeFactory` and decide which `Shape` to create and return. The client calls `createShape()` on any `ShapeFactory` to get the object, without knowing which shape it receives. In larger applications, the superclass can also contain common logic that uses the created object. To add a new shape, we add a new product class and a new creator class, without changing the existing ones.

You can find the implementation of this example in the [code snippet](./factory_method/src).

```mermaid
classDiagram
    class Shape {
        <<interface>>
        +draw() void
    }
    class ShapeFactory {
        <<abstract>>
        +createShape()* Shape
    }
    Shape <|.. Circle
    Shape <|.. Rectangle
    Shape <|.. Square
    ShapeFactory <|-- CircleFactory
    ShapeFactory <|-- RectangleFactory
    ShapeFactory <|-- SquareFactory
    ShapeFactory ..> Shape : returns
    CircleFactory ..> Circle : creates
    RectangleFactory ..> Rectangle : creates
    SquareFactory ..> Square : creates
    MainClass ..> ShapeFactory : uses
    MainClass ..> Shape : uses
```

### Abstract Factory

Now each shape comes in two styles, and all shapes in a drawing must have the same style. `ShapeFactory` becomes an interface with one creation method for each shape. `FilledShapeFactory` creates only filled shapes, and `OutlinedShapeFactory` creates only outlined shapes. `Drawing` receives one factory and gets all its shapes from it, so it cannot mix styles.

To add a new style, we add its shapes and a new factory, without changing `Drawing` or the existing factories. However, adding a new shape, such as a triangle, means changing `ShapeFactory` and every class that implements it.

You can find the implementation of this example in the [code snippet](./abstract_factory/src).

```mermaid
classDiagram
    class Shape {
        <<interface>>
        +draw() void
    }
    class Circle {
        <<interface>>
    }
    class Square {
        <<interface>>
    }
    class Rectangle {
        <<interface>>
    }
    class ShapeFactory {
        <<interface>>
        +createCircle() Circle
        +createSquare() Square
        +createRectangle() Rectangle
    }
    class Drawing {
        -Rectangle rectangle
        -Square square
        -Circle circle
        +draw() void
    }
    Shape <|-- Circle
    Shape <|-- Square
    Shape <|-- Rectangle
    Circle <|.. FilledCircle
    Circle <|.. OutlinedCircle
    Square <|.. FilledSquare
    Square <|.. OutlinedSquare
    Rectangle <|.. FilledRectangle
    Rectangle <|.. OutlinedRectangle
    ShapeFactory <|.. FilledShapeFactory
    ShapeFactory <|.. OutlinedShapeFactory
    FilledShapeFactory ..> FilledCircle : creates
    FilledShapeFactory ..> FilledSquare : creates
    FilledShapeFactory ..> FilledRectangle : creates
    OutlinedShapeFactory ..> OutlinedCircle : creates
    OutlinedShapeFactory ..> OutlinedSquare : creates
    OutlinedShapeFactory ..> OutlinedRectangle : creates
    Drawing ..> ShapeFactory : uses
    Drawing --> Circle
    Drawing --> Square
    Drawing --> Rectangle
    MainClass ..> Drawing : uses
```

## 🔍 Comparison

| | Simple Factory | Factory Method | Abstract Factory |
| --- | --- | --- | --- |
| **Creates** | One type of product | One type of product | A family of related products |
| **Who decides the class** | A condition inside the factory | The creator subclass | The factory object given to the client |
| **Main mechanism** | A single method | Inheritance | Composition |
| **In the example** | `getShape(ShapeType.CIRCLE)` | `CircleFactory` overrides `createShape()` | `FilledShapeFactory` creates all filled shapes |
| **To add a shape** | Edit the factory | Add a product and a creator | Edit every factory |
| **GoF pattern** | No | Yes | Yes |

## 💡 Applicability

- Use **Simple Factory** when there are only a few product types and they rarely change.
- Use **Factory Method** when subclasses should decide which object to create, especially when the superclass has a common workflow that uses the object.
- Use **Abstract Factory** when the client needs several related objects that must match each other.

## 📝 How to Implement

### Simple Factory

1. Define a common interface for the products and implement it in each product class.
2. Create a factory class with a method that receives the product type.
3. In that method, create and return the matching product.

### Factory Method

1. Define a common interface for the products and implement it in each product class.
2. Create an abstract creator class that declares the factory method. It can also use this method in its own logic.
3. Create a subclass of the creator for each product, and override the factory method to return that product.

### Abstract Factory

1. Define an interface for each product in the family.
2. Implement these interfaces for each family, such as filled and outlined.
3. Define an abstract factory interface with one creation method for each product.
4. Create one concrete factory for each family.
5. Pass a concrete factory to the client, and let the client create its products only through the factory interface.

## ⚖️ Pros and Cons

### Simple Factory

**Pros**

- Easy to understand and implement.
- Keeps the creation logic in one place.

**Cons**

- The factory must be edited for every new product.
- The condition grows as more products are added.

### Factory Method

**Pros**

- New products can be added without changing the existing creators.
- The client depends only on the product interface and the abstract creator when it uses the product.

**Cons**

- Can result in a large number of creator classes if there are many products.

### Abstract Factory

**Pros**

- Products from the same factory always match each other.
- New families can be added without changing the client or the existing factories.

**Cons**

- Adding a new product to the family means changing every factory.
- Needs many interfaces and classes, even for a small example.
