import java.io.IOException;

import persistant.FilePersistant;
import persistant.Persistant;
import elements.ImageElement;
import elements.NewLineElement;
import elements.TextElement;
import elements.TabElement;

public class MainClass {
    public static void main(String[] args) {
        Persistant persistant = new FilePersistant("output.txt");
        Document document = new Document();
        DocumentRenderer renderer = new DocumentRenderer();
        DocumentEditor editor = new DocumentEditor(document, renderer, persistant);

        editor.addElement(new TextElement("Hello, World!!"));
        editor.addElement(new NewLineElement());
        editor.addElement(new ImageElement("image1.png"));
        editor.addElement(new NewLineElement());
        editor.addElement(new TabElement());
        editor.addElement(new TextElement("This is a sample document."));

        try {
            editor.saveDocument();
            System.out.println("Document saved successfully.");
        } catch (IOException e) {
            System.err.println("Error saving document: " + e.getMessage());
        }
    }
}
