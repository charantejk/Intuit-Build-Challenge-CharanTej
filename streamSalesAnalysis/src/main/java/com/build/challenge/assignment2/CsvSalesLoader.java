package com.build.challenge.assignment2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Utility for loading sales records from a CSV file in the classpath.
 */
public final class CsvSalesLoader {

    private CsvSalesLoader() {
        // utility class
    }

    public static List<SaleRecord> loadFromClasspath(String resourceName) {
        if (resourceName == null || resourceName.isBlank()) {
            throw new IllegalArgumentException("resourceName must not be null or blank");
        }

        InputStream in = CsvSalesLoader.class.getResourceAsStream("/" + resourceName);
        if (in == null) {
            throw new IllegalArgumentException("Resource not found on classpath: " + resourceName);
        }

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(in, StandardCharsets.UTF_8))) {

            List<SaleRecord> records = new ArrayList<>();
            String line;
            boolean isFirstLine = true;

            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue; // skip blank lines
                }
                if (isFirstLine) {
                    isFirstLine = false;
                    if (line.toLowerCase().startsWith("id,")) {
                        // header row, skip it
                        continue;
                    }
                }

                try {
                    SaleRecord record = SaleRecord.fromCsvLine(line);
                    records.add(record);
                } catch (RuntimeException ex) {
                    // Log and skip bad row instead of killing whole load
                    System.err.println("Skipping invalid CSV row: '" + line + "' - " + ex.getMessage());
                }
            }

            return records;
        } catch (IOException e) {
            throw new RuntimeException("Failed to read CSV resource: " + resourceName, e);
        }
    }
}
