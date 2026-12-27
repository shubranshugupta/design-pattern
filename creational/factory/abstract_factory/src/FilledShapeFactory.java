public class FilledShapeFactory implements ShapeFactory {

    @Override
    public Circle createCircle() {
        return new FilledCircle();
    }

    @Override
    public Square createSquare() {
        return new FilledSquare();
    }

}
