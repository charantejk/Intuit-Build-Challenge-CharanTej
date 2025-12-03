package com.build.challenge.assignment2;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;

/**
 * Main application: loads CSV, runs analyses, prints results to console.
 */
public class SalesAnalysisApp {

    public static void main(String[] args) {
        String resourceName = "sales.csv";
        List<SaleRecord> records = CsvSalesLoader.loadFromClasspath(resourceName);

        System.out.println("Loaded " + records.size() + " sales records from " + resourceName);
        System.out.println();

        BigDecimal totalRevenue = SalesAnalysis.totalRevenue(records);
        System.out.println("Total Revenue: " + totalRevenue);

        System.out.println("\nRevenue by Region:");
        SalesAnalysis.revenueByRegion(records)
                .forEach((region, revenue) ->
                        System.out.println("  " + region + " -> " + revenue));

        System.out.println("\nRevenue by Product:");
        SalesAnalysis.revenueByProduct(records)
                .forEach((product, revenue) ->
                        System.out.println("  " + product + " -> " + revenue));

        System.out.println("\nRevenue by Category:");
        SalesAnalysis.revenueByCategory(records)
                .forEach((category, revenue) ->
                        System.out.println("  " + category + " -> " + revenue));

        BigDecimal avgOrder = SalesAnalysis.averageOrderValue(records);
        System.out.println("\nAverage Order Value: " + avgOrder);

        System.out.println("\nMonthly Revenue:");
        Map<YearMonth, BigDecimal> monthly = SalesAnalysis.monthlyRevenue(records);
        monthly.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(e ->
                        System.out.println("  " + e.getKey() + " -> " + e.getValue()));

        System.out.println("\nTop 3 Products by Revenue:");
        SalesAnalysis.topNProductsByRevenue(records, 3)
                .forEach(p -> System.out.println("  " + p));
    }
}
