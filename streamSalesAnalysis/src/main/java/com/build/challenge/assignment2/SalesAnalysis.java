package com.build.challenge.assignment2;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.YearMonth;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Contains data analysis methods using Java Streams.
 */
public final class SalesAnalysis {

    private SalesAnalysis() {
    }

    public static BigDecimal totalRevenue(List<SaleRecord> records) {
        Objects.requireNonNull(records, "records must not be null");
        return records.stream()
                .map(SaleRecord::getRevenue)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public static Map<String, BigDecimal> revenueByRegion(List<SaleRecord> records) {
        Objects.requireNonNull(records, "records must not be null");
        return records.stream()
                .collect(Collectors.groupingBy(
                        SaleRecord::getRegion,
                        Collectors.reducing(
                                BigDecimal.ZERO,
                                SaleRecord::getRevenue,
                                BigDecimal::add
                        )
                ));
    }

    public static Map<String, BigDecimal> revenueByProduct(List<SaleRecord> records) {
        Objects.requireNonNull(records, "records must not be null");
        return records.stream()
                .collect(Collectors.groupingBy(
                        SaleRecord::getProduct,
                        Collectors.reducing(
                                BigDecimal.ZERO,
                                SaleRecord::getRevenue,
                                BigDecimal::add
                        )
                ));
    }

    public static Map<String, BigDecimal> revenueByCategory(List<SaleRecord> records) {
        Objects.requireNonNull(records, "records must not be null");
        return records.stream()
                .collect(Collectors.groupingBy(
                        SaleRecord::getCategory,
                        Collectors.reducing(
                                BigDecimal.ZERO,
                                SaleRecord::getRevenue,
                                BigDecimal::add
                        )
                ));
    }

    public static BigDecimal averageOrderValue(List<SaleRecord> records) {
        Objects.requireNonNull(records, "records must not be null");
        if (records.isEmpty()) {
            return BigDecimal.ZERO;
        }
        BigDecimal total = totalRevenue(records);
        return total.divide(BigDecimal.valueOf(records.size()), 2, RoundingMode.HALF_UP);
    }

    public static Map<YearMonth, BigDecimal> monthlyRevenue(List<SaleRecord> records) {
        Objects.requireNonNull(records, "records must not be null");
        return records.stream()
                .collect(Collectors.groupingBy(
                        r -> YearMonth.from(r.getDate()),
                        Collectors.reducing(
                                BigDecimal.ZERO,
                                SaleRecord::getRevenue,
                                BigDecimal::add
                        )
                ));
    }

    public static List<String> topNProductsByRevenue(List<SaleRecord> records, int n) {
        Objects.requireNonNull(records, "records must not be null");
        if (n <= 0) {
            throw new IllegalArgumentException("n must be > 0");
        }

        Map<String, BigDecimal> revenueByProduct = revenueByProduct(records);

        return revenueByProduct.entrySet().stream()
                .sorted(Map.Entry.<String, BigDecimal>comparingByValue(Comparator.reverseOrder()))
                .limit(n)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }
}
