package virtual;

// Proxy
public class ImageProxy implements Image {
    private final String file;
    private RealImage realImage;

    ImageProxy(String file) {
        this.file = file;
    }

    @Override
    public void display() {
        if (realImage == null) {
            realImage = new RealImage(file); // created only when needed
        }
        realImage.display();
    }
}
