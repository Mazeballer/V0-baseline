package org.example;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class DataExporter {

    private final InventoryRepository repo = new InventoryRepository();
    private final JsonSerializer serializer = new JsonSerializer();

    /**
     * Exports inventory to "exports/inventory.json" (relative to the working directory)
     * and prints the absolute path. Works on Linux/Windows/macOS.
     */
    public void export() {
        try {
            // 1) Gather data
            List<Product> products = repo.getAll();

            // 2) Serialize to JSON string (you already have this)
            String json = serializer.toJson(products);

            // 3) Resolve a portable path (no hardcoded C:\ or /)
            Path outPath = Paths.get("exports", "inventory.json").toAbsolutePath();

            // 4) Ensure parent folder exists
            Path parent = outPath.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }

            // 5) Write JSON text in UTF-8
            Files.writeString(outPath, json, StandardCharsets.UTF_8);

            // 6) Tell the user exactly where it went (OS-correct path)
            System.out.println("Exported to " + outPath);

        } catch (IOException e) {
            System.err.println("Export failed: " + e.getMessage());
            e.printStackTrace();
            // Optional: non-zero exit to signal failure if you want
            // System.exit(1);
        }
    }
}
