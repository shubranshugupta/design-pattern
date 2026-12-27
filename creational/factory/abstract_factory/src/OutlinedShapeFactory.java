public class OutlinedShapeFactory implements ShapeFactory {

    @Override
    public Circle createCircle() {
        return new OutlinedCircle();
    }

    @Override
    public Square createSquare() {
        return new OutlinedSquare();
    }

}
