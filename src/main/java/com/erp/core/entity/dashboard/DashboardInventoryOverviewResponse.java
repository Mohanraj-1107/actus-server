package com.erp.core.entity.dashboard;

import java.util.List;

/** Inventory health overview scoped to the current organisation. */
public record DashboardInventoryOverviewResponse(
        long totalStockItems,
        long lowStockCount,
        long outOfStockCount,
        List<LowStockProductResponse> lowStockProducts
) {
}
