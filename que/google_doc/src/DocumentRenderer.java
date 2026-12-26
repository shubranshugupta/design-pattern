import java.util.List;
import elements.DocumentElement;

public class DocumentRenderer {
    public String renderDocument(List<DocumentElement> document) {
        StringBuilder sb = new StringBuilder();
        for (DocumentElement element : document) {
            sb.append(element.render());
        }
        return sb.toString();
    }
}
