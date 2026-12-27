package com.erp.core.entity.product;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UpdateProductRequest {

	@NotBlank(message = "Product code cannot be blank")
	@Size(min = 1, max = 50, message = "Product code must be between 1 and 50 characters")
	private String productCode;

	@NotBlank(message = "Product name cannot be blank")
	@Size(min = 1, max = 100, message = "Product name must be between 1 and 100 characters")
	private String productName;

	@DecimalMin(value = "0.0", inclusive = false, message = "Purchase price must be greater than 0")
	@DecimalMax(value = "10000000", message = "Purchase price cannot exceed 10,000,000")
	private Double purchasePrice;

	@DecimalMin(value = "0.0", inclusive = false, message = "Selling price must be greater than 0")
	@DecimalMax(value = "10000000", message = "Selling price cannot exceed 10,000,000")
	private Double sellingPrice;

	@DecimalMin(value = "0.0", message = "Tax rate cannot be negative")
	@DecimalMax(value = "100.0", message = "Tax rate cannot exceed 100")
	private Double taxRate;

	@DecimalMin(value = "0.0", message = "Minimum stock cannot be negative")
	private Double minimumStock;

	private Unit unit;

	public String getProductCode() { return productCode; }
	public void setProductCode(String productCode) { this.productCode = productCode; }
	public String getProductName() { return productName; }
	public void setProductName(String productName) { this.productName = productName; }
	public Double getPurchasePrice() { return purchasePrice; }
	public void setPurchasePrice(Double purchasePrice) { this.purchasePrice = purchasePrice; }
	public Double getSellingPrice() { return sellingPrice; }
	public void setSellingPrice(Double sellingPrice) { this.sellingPrice = sellingPrice; }
	public Double getTaxRate() { return taxRate; }
	public void setTaxRate(Double taxRate) { this.taxRate = taxRate; }
	public Double getMinimumStock() { return minimumStock; }
	public void setMinimumStock(Double minimumStock) { this.minimumStock = minimumStock; }
	public Unit getUnit() { return unit; }
	public void setUnit(Unit unit) { this.unit = unit; }
}
