package shape.outlined;

import shape.Rectangle;

public class OutlinedRectangle implements Rectangle {

    @Override
    public void draw() {
        System.out.println("Inside OutlinedRectangle::draw() method.");
    }

}
