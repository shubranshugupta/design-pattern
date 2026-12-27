public abstract class ShapeFactory {

    // Factory method: subclasses decide which shape to create
    protected abstract Shape createShape();

    public void drawShape() {
        Shape shape = createShape();
        shape.draw();
    }

}
