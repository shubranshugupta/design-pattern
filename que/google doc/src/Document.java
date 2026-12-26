import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

import elements.DocumentElement;

public class Document {
    private List<DocumentElement> elements;

    public Document() {
        this.elements = new ArrayList<>();
    }

    public void add(DocumentElement element) {
        elements.add(element);
    }

    public List<DocumentElement> getElements() {
        return Collections.unmodifiableList(elements);
    }
}
