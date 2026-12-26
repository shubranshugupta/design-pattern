package persistant;

public class MysqlPersistant implements Persistant {
    private String connectionString;

    public MysqlPersistant(String connectionString) {
        this.connectionString = connectionString;
    }

    @Override
    public void save(String data) throws java.io.IOException {
        // Implement MySQL saving logic here
        System.out.println("Connecting to MySQL database with connection string: " + connectionString);
        System.out.println("Saving data to MySQL database: " + data);
    }
}
