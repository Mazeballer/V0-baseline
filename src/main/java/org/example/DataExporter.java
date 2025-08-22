package org.example;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

public class DataExporter {
    private final InventoryRepository repo;
    private final JsonSerializer serializer;

    public DataExporter() {
        // Hardwired concrete dependencies (no patterns)
        this.repo = new InventoryRepository();
        this.serializer = new JsonSerializer();
    }

    public void export() {
        // Non-portable: hardcoded Windows-style path & folder
        String root = "C:\\exports"; // will look wrong on Linux/macOS
        String file = root + "\\inventory.json";

        try {
            Files.createDirectories(Paths.get(root)); // will create C:\exports on Windows only
            String json = serializer.toJson(repo.getAll());
            Files.write(Paths.get(file), json.getBytes(StandardCharsets.UTF_8),
                    StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            System.out.println("Exported to " + file);
        } catch (IOException e) {
            System.err.println("Export failed: " + e.getMessage());
        }
    }
}
