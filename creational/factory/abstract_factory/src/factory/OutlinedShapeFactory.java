package factory;

import shape.Circle;
import shape.Rectangle;
import shape.Square;
import shape.outlined.OutlinedCircle;
import shape.outlined.OutlinedRectangle;
import shape.outlined.OutlinedSquare;

public class OutlinedShapeFactory implements ShapeFactory {

    @Override
    public Circle createCircle() {
        return new OutlinedCircle();
    }

    @Override
    public Square createSquare() {
        return new OutlinedSquare();
    }

    @Override
    public Rectangle createRectangle() {
        return new OutlinedRectangle();
    }

}
