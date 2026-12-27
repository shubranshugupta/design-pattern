package factory;

import shape.Circle;
import shape.Rectangle;
import shape.Square;
import shape.filled.FilledCircle;
import shape.filled.FilledRectangle;
import shape.filled.FilledSquare;

public class FilledShapeFactory implements ShapeFactory {

    @Override
    public Circle createCircle() {
        return new FilledCircle();
    }

    @Override
    public Square createSquare() {
        return new FilledSquare();
    }

    @Override
    public Rectangle createRectangle() {
        return new FilledRectangle();
    }

}
