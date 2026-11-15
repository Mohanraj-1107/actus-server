package com.erp.core.entity.dashboard;

import java.util.List;

/** Purchase analytics overview scoped to the current organisation. */
public record DashboardPurchaseOverviewResponse(
        long totalPurchaseCount,
        long draftPurchaseCount,
        long completedPurchaseCount,
        long cancelledPurchaseCount,
        double totalSpend,
        double totalTax,
        List<StatusCountResponse> purchasesByStatus
) {
}
