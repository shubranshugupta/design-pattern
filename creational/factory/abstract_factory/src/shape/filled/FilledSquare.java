package shape.filled;

import shape.Square;

public class FilledSquare implements Square {

    @Override
    public void draw() {
        System.out.println("Inside FilledSquare::draw() method.");
    }

}
