package com.erp.core.entity.dashboard;

import java.util.List;

/** Sales analytics overview scoped to the current organisation. */
public record DashboardSalesOverviewResponse(
        long totalSalesCount,
        long draftSalesCount,
        long completedSalesCount,
        long cancelledSalesCount,
        double totalRevenue,
        double totalTax,
        List<StatusCountResponse> salesByStatus
) {
}
