import elements.DocumentElement;
import persistant.Persistant;

public class DocumentEditor {
    private Document document;
    private DocumentRenderer renderer;
    private Persistant persistant;

    public DocumentEditor(Document document, DocumentRenderer renderer, Persistant persistant) {
        this.document = document;
        this.renderer = renderer;
        this.persistant = persistant;
    }

    public void addElement(DocumentElement element) {
        document.add(element);
    }

    public String renderDocument() {
        return renderer.renderDocument(document.getElements());
    }

    public void saveDocument() throws java.io.IOException {
        persistant.save(renderDocument());
    }
}
