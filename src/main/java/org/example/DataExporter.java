package org.example;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

public class DataExporter {
    private final InventoryRepository repo;
    private final CsvSerializer serializer;  // changed type

    public DataExporter() {
        // Hardwired concrete dependencies
        this.repo = new InventoryRepository();
        this.serializer = new CsvSerializer();  // use CSV serializer
    }

    public void export() {
        // Keep the original Windows style path for V0
        String root = "C:\\exports";
        String file = root + "\\inventory.csv";  // change extension to .csv

        try {
            Files.createDirectories(Paths.get(root));
            String csv = serializer.toCsv(repo.getAll());  // serialize to CSV
            Files.write(Paths.get(file), csv.getBytes(StandardCharsets.UTF_8),
                    StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            System.out.println("Exported to " + file);
        } catch (IOException e) {
            System.err.println("Export failed: " + e.getMessage());
        }
    }
}
