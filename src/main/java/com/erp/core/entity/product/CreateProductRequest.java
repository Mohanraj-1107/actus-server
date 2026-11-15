package com.erp.core.entity.product;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class CreateProductRequest {

	@NotBlank(message = "Product code is required")
	@Size(min = 1, max = 50, message = "Product code must be between 1 and 50 characters")
	private String productCode;

	@NotBlank(message = "Product name is required")
	@Size(min = 1, max = 100, message = "Product name must be between 1 and 100 characters")
	private String productName;

	@DecimalMin(value = "0.0", inclusive = false, message = "Purchase price must be greater than 0")
	@DecimalMax(value = "10000000", message = "Purchase price cannot exceed 10,000,000")
	private double purchasePrice;

	@DecimalMin(value = "0.0", inclusive = false, message = "Selling price must be greater than 0")
	@DecimalMax(value = "10000000", message = "Selling price cannot exceed 10,000,000")
	private double sellingPrice;

	@DecimalMin(value = "0.0", message = "Tax rate cannot be negative")
	@DecimalMax(value = "100.0", message = "Tax rate cannot exceed 100")
	private double taxRate;

	@DecimalMin(value = "0.0", message = "Minimum stock cannot be negative")
	private double minimumStock = 0.0;

	private Unit unit = Unit.KG;

	public String getProductCode() { return productCode; }
	public void setProductCode(String productCode) { this.productCode = productCode; }
	public String getProductName() { return productName; }
	public void setProductName(String productName) { this.productName = productName; }
	public double getPurchasePrice() { return purchasePrice; }
	public void setPurchasePrice(double purchasePrice) { this.purchasePrice = purchasePrice; }
	public double getSellingPrice() { return sellingPrice; }
	public void setSellingPrice(double sellingPrice) { this.sellingPrice = sellingPrice; }
	public double getTaxRate() { return taxRate; }
	public void setTaxRate(double taxRate) { this.taxRate = taxRate; }
	public double getMinimumStock() { return minimumStock; }
	public void setMinimumStock(double minimumStock) { this.minimumStock = minimumStock; }
	public Unit getUnit() { return unit; }
	public void setUnit(Unit unit) { this.unit = unit; }
}
