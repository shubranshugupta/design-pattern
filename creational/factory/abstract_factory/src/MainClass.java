public class MainClass {
    public static void main(String[] args) throws Exception {
        drawShapes(new FilledShapeFactory());
        drawShapes(new OutlinedShapeFactory());
    }

    // Both shapes come from the same factory, so their styles always match
    private static void drawShapes(ShapeFactory shapeFactory) {
        Circle circle = shapeFactory.createCircle();
        Square square = shapeFactory.createSquare();

        circle.draw();
        square.draw();
    }
}
