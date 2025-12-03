package com.build.challenge.assignment2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class SalesAnalysisTest {

    private List<SaleRecord> records;

    @BeforeEach
    void setUp() {
        records = List.of(
                new SaleRecord("1", LocalDate.of(2024, 1, 1),
                        "North", "Laptop", "Electronics", 2,
                        new BigDecimal("1000.00"), "Alice"),
                new SaleRecord("2", LocalDate.of(2024, 1, 15),
                        "South", "Phone", "Electronics", 1,
                        new BigDecimal("500.00"), "Bob"),
                new SaleRecord("3", LocalDate.of(2024, 2, 5),
                        "North", "Desk", "Furniture", 3,
                        new BigDecimal("200.00"), "Alice")
        );
    }

    @Test
    void totalRevenueCalculatesCorrectly() {
        BigDecimal total = SalesAnalysis.totalRevenue(records);
        assertEquals(new BigDecimal("3100.00"), total);
    }

    @Test
    void revenueByRegionGroupsCorrectly() {
        Map<String, BigDecimal> byRegion = SalesAnalysis.revenueByRegion(records);
        assertEquals(new BigDecimal("2600.00"), byRegion.get("North"));
        assertEquals(new BigDecimal("500.00"), byRegion.get("South"));
    }

    @Test
    void revenueByProductGroupsCorrectly() {
        Map<String, BigDecimal> byProduct = SalesAnalysis.revenueByProduct(records);
        assertEquals(new BigDecimal("2000.00"), byProduct.get("Laptop"));
        assertEquals(new BigDecimal("500.00"), byProduct.get("Phone"));
        assertEquals(new BigDecimal("600.00"), byProduct.get("Desk"));
    }

    @Test
    void revenueByCategoryGroupsCorrectly() {
        Map<String, BigDecimal> byCategory = SalesAnalysis.revenueByCategory(records);
        assertEquals(new BigDecimal("2500.00"), byCategory.get("Electronics"));
        assertEquals(new BigDecimal("600.00"), byCategory.get("Furniture"));
    }

    @Test
    void averageOrderValueHandlesNonEmpty() {
        BigDecimal avg = SalesAnalysis.averageOrderValue(records);
        assertEquals(new BigDecimal("1033.33"), avg); // 3100 / 3 = 1033.333...
    }

    @Test
    void averageOrderValueHandlesEmptyList() {
        BigDecimal avg = SalesAnalysis.averageOrderValue(List.of());
        assertEquals(BigDecimal.ZERO, avg);
    }

    @Test
    void monthlyRevenueGroupsByYearMonth() {
        Map<YearMonth, BigDecimal> monthly = SalesAnalysis.monthlyRevenue(records);
        assertEquals(new BigDecimal("2500.00"), monthly.get(YearMonth.of(2024, 1)));
        assertEquals(new BigDecimal("600.00"), monthly.get(YearMonth.of(2024, 2)));
    }

    @Test
    void topNProductsByRevenueReturnsSorted() {
        List<String> top2 = SalesAnalysis.topNProductsByRevenue(records, 2);
        assertEquals(List.of("Laptop", "Desk"), top2);
    }

    @Test
    void topNProductsRejectsNonPositiveN() {
        assertThrows(IllegalArgumentException.class,
                () -> SalesAnalysis.topNProductsByRevenue(records, 0));
    }
}
