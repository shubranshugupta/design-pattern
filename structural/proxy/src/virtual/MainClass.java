package virtual;

// Client
public class MainClass {
    public static void main(String[] args) {
        Image image = new ImageProxy("photo.png");
        System.out.println("Proxy created");
        image.display(); // loads and displays
        image.display(); // only displays
    }
}
