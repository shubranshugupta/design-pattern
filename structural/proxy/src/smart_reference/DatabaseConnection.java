package smart_reference;

// Real Subject
public class DatabaseConnection implements Connection {
    @Override
    public void open() {
        System.out.println("Connection opened");
    }

    @Override
    public void close() {
        System.out.println("Connection closed");
    }
}
