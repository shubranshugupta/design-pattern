package elements;

public class TextElement implements DocumentElement {
    private String text;
    
    public TextElement(String text) {
        this.text = text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    @Override
    public String render() {
        return text;
    }
    
}
