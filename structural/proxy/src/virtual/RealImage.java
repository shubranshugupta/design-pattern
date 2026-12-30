package virtual;

// Real Subject
public class RealImage implements Image {
    private final String file;

    RealImage(String file) {
        this.file = file;
        System.out.println("Loading " + file); // expensive operation
    }

    @Override
    public void display() {
        System.out.println("Displaying " + file);
    }
}
