package com.build.challenge.assignment2;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

/**
 * Represents a single sales record parsed from the CSV file.
 */
public final class SaleRecord {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private final String id;
    private final LocalDate date;
    private final String region;
    private final String product;
    private final String category;
    private final int quantity;
    private final BigDecimal unitPrice;
    private final String salesRep;

    public SaleRecord(String id,
                      LocalDate date,
                      String region,
                      String product,
                      String category,
                      int quantity,
                      BigDecimal unitPrice,
                      String salesRep) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.date = Objects.requireNonNull(date, "date must not be null");
        this.region = Objects.requireNonNull(region, "region must not be null");
        this.product = Objects.requireNonNull(product, "product must not be null");
        this.category = Objects.requireNonNull(category, "category must not be null");
        if (quantity < 0) {
            throw new IllegalArgumentException("quantity must be >= 0");
        }
        this.quantity = quantity;
        this.unitPrice = Objects.requireNonNull(unitPrice, "unitPrice must not be null");
        if (unitPrice.signum() < 0) {
            throw new IllegalArgumentException("unitPrice must be >= 0");
        }
        this.salesRep = Objects.requireNonNull(salesRep, "salesRep must not be null");
    }

    public String getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getRegion() {
        return region;
    }

    public String getProduct() {
        return product;
    }

    public String getCategory() {
        return category;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public String getSalesRep() {
        return salesRep;
    }

    public BigDecimal getRevenue() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    public static SaleRecord fromCsvLine(String line) {
        // Expected format:
        // id,date,region,product,category,quantity,unit_price,sales_rep
        String[] parts = line.split(",", -1);
        if (parts.length != 8) {
            throw new IllegalArgumentException("Invalid CSV line (expected 8 columns): " + line);
        }

        String id = parts[0].trim();
        LocalDate date = LocalDate.parse(parts[1].trim(), DATE_FORMATTER);
        String region = parts[2].trim();
        String product = parts[3].trim();
        String category = parts[4].trim();
        int quantity = Integer.parseInt(parts[5].trim());
        BigDecimal unitPrice = new BigDecimal(parts[6].trim());
        String salesRep = parts[7].trim();

        return new SaleRecord(id, date, region, product, category, quantity, unitPrice, salesRep);
    }

    @Override
    public String toString() {
        return "SaleRecord{" +
                "id='" + id + '\'' +
                ", date=" + date +
                ", region='" + region + '\'' +
                ", product='" + product + '\'' +
                ", category='" + category + '\'' +
                ", quantity=" + quantity +
                ", unitPrice=" + unitPrice +
                ", salesRep='" + salesRep + '\'' +
                '}';
    }
}
