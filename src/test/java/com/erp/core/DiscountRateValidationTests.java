package com.erp.core;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;

import org.junit.jupiter.api.Test;

import com.erp.core.entity.purchase.CreatePurchaseRequest;
import com.erp.core.entity.purchase.PurchaseItemRequest;
import com.erp.core.entity.sale.CreateSaleRequest;
import com.erp.core.entity.sale.SaleItemRequest;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;

class DiscountRateValidationTests {

	private final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

	@Test
	void saleAcceptsZeroTaxAndDiscountRates() {
		CreateSaleRequest request = new CreateSaleRequest();
		request.setCustomerId(1L);
		request.setItems(java.util.List.of(validSaleItem(0.0, 0.0)));

		assertTrue(validator.validate(request).isEmpty());
	}

	@Test
	void purchaseAcceptsZeroTaxAndDiscountRates() {
		CreatePurchaseRequest request = new CreatePurchaseRequest();
		request.setSupplierId(1L);
		request.setItems(java.util.List.of(validPurchaseItem(0.0, 0.0)));

		assertTrue(validator.validate(request).isEmpty());
	}

	@Test
	void saleRejectsNegativeDiscountRate() {
		CreateSaleRequest request = new CreateSaleRequest();
		request.setCustomerId(1L);
		request.setItems(java.util.List.of(validSaleItem(0.0, -0.01)));

		Set<ConstraintViolation<CreateSaleRequest>> violations = validator.validate(request);
		assertTrue(violations.stream().anyMatch(v -> v.getMessage().equals("Discount rate cannot be negative")));
	}

	@Test
	void purchaseRejectsDiscountRateAboveOneHundred() {
		CreatePurchaseRequest request = new CreatePurchaseRequest();
		request.setSupplierId(1L);
		request.setItems(java.util.List.of(validPurchaseItem(0.0, 100.01)));

		Set<ConstraintViolation<CreatePurchaseRequest>> violations = validator.validate(request);
		assertTrue(violations.stream().anyMatch(v -> v.getMessage().equals("Discount rate cannot exceed 100")));
	}

	private SaleItemRequest validSaleItem(double taxRate, double discountRate) {
		SaleItemRequest item = new SaleItemRequest();
		item.setProductId(1L);
		item.setQuantity(1.0);
		item.setUnitPrice(1.0);
		item.setTaxRate(taxRate);
		item.setDiscountRate(discountRate);
		return item;
	}

	private PurchaseItemRequest validPurchaseItem(double taxRate, double discountRate) {
		PurchaseItemRequest item = new PurchaseItemRequest();
		item.setProductId(1L);
		item.setQuantity(1.0);
		item.setUnitPrice(1.0);
		item.setTaxRate(taxRate);
		item.setDiscountRate(discountRate);
		return item;
	}
}
