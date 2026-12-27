package shape.outlined;

import shape.Square;

public class OutlinedSquare implements Square {

    @Override
    public void draw() {
        System.out.println("Inside OutlinedSquare::draw() method.");
    }

}
