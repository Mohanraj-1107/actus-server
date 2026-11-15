package com.erp.core.entity.dashboard;

/** A product whose stock is at or below its minimum stock level. */
public record LowStockProductResponse(
        long productId,
        String productName,
        double quantity,
        double minimumStock
) {
}
