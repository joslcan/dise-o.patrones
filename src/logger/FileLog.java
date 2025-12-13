package logger;

import java.io.FileWriter;
import java.io.IOException;

public class FileLog implements LogChannel {
    private final String filePath;

    public FileLog(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public void write(String message) {
        try (FileWriter writer = new FileWriter(filePath, true)) {
            writer.write("[Archivo] " + message + "\n");
        } catch (IOException e) {
            System.out.println("Error al escribir en archivo: " + e.getMessage());
        }
    }
}
