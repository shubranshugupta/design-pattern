package persistant;

public class FilePersistant implements Persistant {
    private String filename;

    public FilePersistant(String filename) {
        this.filename = filename;
    }

    @Override
    public void save(String data) throws java.io.IOException {
        try (java.io.BufferedWriter writer = new java.io.BufferedWriter(new java.io.FileWriter(filename))) {
            writer.write(data);
        }
    }
    
}
