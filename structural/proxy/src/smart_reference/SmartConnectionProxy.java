package smart_reference;

// Proxy
public class SmartConnectionProxy implements Connection {
    private final Connection realConnection;
    private int users = 0;

    SmartConnectionProxy(Connection realConnection) {
        this.realConnection = realConnection;
    }

    @Override
    public synchronized void open() {
        if (users == 0) {
            realConnection.open(); // first user
        }
        users++;
        System.out.println("Active users: " + users);
    }

    @Override
    public synchronized void close() {
        if (users == 0) {
            return; // already closed
        }
        users--;
        System.out.println("Active users: " + users);
        if (users == 0) {
            realConnection.close(); // last user
        }
    }
}
