public class MainClass {
    public static void main(String[] args) throws Exception {
        ShapeFactory rectangleFactory = new RectangleFactory();
        rectangleFactory.drawShape();

        ShapeFactory squareFactory = new SquareFactory();
        squareFactory.drawShape();

        ShapeFactory circleFactory = new CircleFactory();
        circleFactory.drawShape();
    }
}
