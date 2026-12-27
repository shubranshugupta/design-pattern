package drawing;

import factory.ShapeFactory;
import shape.Circle;
import shape.Rectangle;
import shape.Square;

public class Drawing {

    private final Rectangle rectangle;
    private final Square square;
    private final Circle circle;

    // All shapes come from the same factory, so their styles always match
    public Drawing(ShapeFactory shapeFactory) {
        this.rectangle = shapeFactory.createRectangle();
        this.square = shapeFactory.createSquare();
        this.circle = shapeFactory.createCircle();
    }

    public void draw() {
        rectangle.draw();
        square.draw();
        circle.draw();
    }

}
