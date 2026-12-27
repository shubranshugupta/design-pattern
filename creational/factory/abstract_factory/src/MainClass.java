import drawing.Drawing;
import factory.FilledShapeFactory;
import factory.OutlinedShapeFactory;

public class MainClass {
    public static void main(String[] args) throws Exception {
        Drawing filledDrawing = new Drawing(new FilledShapeFactory());
        filledDrawing.draw();

        Drawing outlinedDrawing = new Drawing(new OutlinedShapeFactory());
        outlinedDrawing.draw();
    }
}
