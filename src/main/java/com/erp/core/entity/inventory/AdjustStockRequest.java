package com.erp.core.entity.inventory;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Positive;

public class AdjustStockRequest {

	@Positive(message = "Quantity must be greater than zero")
	@Max(value = 1000000, message = "Quantity cannot exceed 1,000,000")
	private double quantity;

	public double getQuantity() {
		return quantity;
	}

	public void setQuantity(double quantity) {
		this.quantity = quantity;
	}
}
