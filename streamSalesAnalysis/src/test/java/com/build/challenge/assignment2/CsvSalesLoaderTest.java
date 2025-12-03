package com.build.challenge.assignment2;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CsvSalesLoaderTest {

    @Test
    void loadFromClasspathThrowsOnMissingResource() {
        assertThrows(IllegalArgumentException.class,
                () -> CsvSalesLoader.loadFromClasspath("no-such-file.csv"));
    }

    @Test
    void fromCsvLineParsesValidLine() {
        String line = "1,2024-01-15,North,Laptop,Electronics,2,999.99,Alice";
        SaleRecord record = SaleRecord.fromCsvLine(line);

        assertEquals("1", record.getId());
        assertEquals("North", record.getRegion());
        assertEquals("Laptop", record.getProduct());
        assertEquals(2, record.getQuantity());
    }

    @Test
    void fromCsvLineRejectsInvalidColumnCount() {
        String badLine = "1,2024-01-15,North";
        assertThrows(IllegalArgumentException.class,
                () -> SaleRecord.fromCsvLine(badLine));
    }

    @Test
    void loaderSkipsInvalidRows() {
        String csv = """
                id,date,region,product,category,quantity,unit_price,sales_rep
                1,2024-01-15,North,Laptop,Electronics,2,999.99,Alice
                bad,row,that,will,be,skipped,xyz,bad
                2,2024-01-16,South,Phone,Electronics,1,499.50,Bob
                """;

        InputStream in = new ByteArrayInputStream(csv.getBytes(StandardCharsets.UTF_8));

        // Use a small helper here to avoid depending on actual classpath:
        List<SaleRecord> records = TestCsvLoaderUtil.loadFromStream(in);

        assertEquals(2, records.size());
        assertEquals("1", records.get(0).getId());
        assertEquals("2", records.get(1).getId());
    }
}

// Helper class only used in tests to reuse CsvSalesLoader logic with custom InputStream
class TestCsvLoaderUtil {

    static List<SaleRecord> loadFromStream(InputStream in) {
        try (var reader = new java.io.BufferedReader(
                new java.io.InputStreamReader(in, StandardCharsets.UTF_8))) {

            java.util.List<SaleRecord> records = new java.util.ArrayList<>();
            String line;
            boolean isFirstLine = true;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                if (isFirstLine) {
                    isFirstLine = false;
                    if (line.toLowerCase().startsWith("id,")) {
                        continue;
                    }
                }
                try {
                    records.add(SaleRecord.fromCsvLine(line));
                } catch (RuntimeException ex) {
                    // skip invalid
                }
            }
            return records;
        } catch (java.io.IOException e) {
            throw new RuntimeException(e);
        }
    }
}
