package com.erp.core.entity.purchase;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class PurchaseItemRequest {

	@NotNull(message = "Product ID is required")
	private Long productId;

	@Positive(message = "Quantity must be greater than zero")
	@Max(value = 1000000, message = "Quantity cannot exceed 1,000,000")
	private double quantity;

	@Positive(message = "Unit price must be greater than zero")
	@Max(value = 10000000, message = "Unit price cannot exceed 10,000,000")
	private double unitPrice;

	@DecimalMin(value = "0.0", inclusive = false, message = "Tax rate cannot be negative")
	@DecimalMax(value = "100.0", message = "Tax rate cannot exceed 100")
	private double taxRate = 0.0;

	@DecimalMin(value = "0.0", inclusive = false, message = "Discount rate cannot be negative")
	@DecimalMax(value = "100.0", message = "Discount rate cannot exceed 100")
	private double discountRate = 0.0;

	public Long getProductId() {
		return productId;
	}

	public void setProductId(Long productId) {
		this.productId = productId;
	}

	public double getQuantity() {
		return quantity;
	}

	public void setQuantity(double quantity) {
		this.quantity = quantity;
	}

	public double getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(double unitPrice) {
		this.unitPrice = unitPrice;
	}

	public double getTaxRate() {
		return taxRate;
	}

	public void setTaxRate(double taxRate) {
		this.taxRate = taxRate;
	}

	public double getDiscountRate() {
		return discountRate;
	}

	public void setDiscountRate(double discountRate) {
		this.discountRate = discountRate;
	}
}
