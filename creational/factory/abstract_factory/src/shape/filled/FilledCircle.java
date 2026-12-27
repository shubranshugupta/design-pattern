package shape.filled;

import shape.Circle;

public class FilledCircle implements Circle {

    @Override
    public void draw() {
        System.out.println("Inside FilledCircle::draw() method.");
    }

}
