package shape.outlined;

import shape.Circle;

public class OutlinedCircle implements Circle {

    @Override
    public void draw() {
        System.out.println("Inside OutlinedCircle::draw() method.");
    }

}
