package data;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

public class FileSource implements DataSource {
    private String filename;

    public FileSource(String filename) {
        this.filename = filename;
    }

    @Override
    public void writeData(String data) {
        File file = new File(filename);
        // write data to file
        try (OutputStream os = new FileOutputStream(file)) {
            os.write(data.getBytes(StandardCharsets.UTF_8));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public String readData() {
        File file = new File(filename);
        // read data from file
        try {
            return new String(Files.readAllBytes(file.toPath()), StandardCharsets.UTF_8);
        } catch (IOException e) {
            return null;
        }
    }
}
