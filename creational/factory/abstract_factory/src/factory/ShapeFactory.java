package factory;

import shape.Circle;
import shape.Rectangle;
import shape.Square;

// Abstract factory: declares one creation method for each shape in the family
public interface ShapeFactory {

    Circle createCircle();

    Square createSquare();

    Rectangle createRectangle();

}
