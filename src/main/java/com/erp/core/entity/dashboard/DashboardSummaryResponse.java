package com.erp.core.entity.dashboard;

import java.time.Instant;

/**
 * Consolidated KPI summary for the organisation dashboard.
 * All values are scoped to the current organisation.
 */
public record DashboardSummaryResponse(
        long totalProducts,
        long totalCustomers,
        long totalSuppliers,
        long lowStockCount,
        long outOfStockCount,
        long completedSalesCount,
        double totalRevenue,
        long completedPurchaseCount,
        double totalPurchaseSpend,
        Instant generatedAt
) {
}
