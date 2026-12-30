package smart_reference;

// Client
public class MainClass {
    public static void main(String[] args) {
        Connection connection = new SmartConnectionProxy(new DatabaseConnection());
        connection.open();  // user A
        connection.open();  // user B
        connection.close(); // user A leaves, connection stays open
        connection.close(); // user B leaves, connection closes
    }
}
