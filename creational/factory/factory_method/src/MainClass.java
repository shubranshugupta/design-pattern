public class MainClass {
    public static void main(String[] args) throws Exception {
        drawShape(new RectangleFactory());
        drawShape(new SquareFactory());
        drawShape(new CircleFactory());
    }

    // Works with any factory, without knowing which shape it creates
    private static void drawShape(ShapeFactory shapeFactory) {
        Shape shape = shapeFactory.createShape();
        shape.draw();
    }
}
