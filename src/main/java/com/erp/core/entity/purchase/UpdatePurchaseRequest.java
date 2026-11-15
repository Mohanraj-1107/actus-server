package com.erp.core.entity.purchase;

import java.time.Instant;
import java.util.List;

import jakarta.validation.constraints.Size;
import jakarta.validation.Valid;

public class UpdatePurchaseRequest {

	private Long supplierId;

	private Instant purchasedDate;

	@Size(min = 1, max = 150, message = "Purchase must contain between 1 and 150 items")
	@Valid
	private List<PurchaseItemRequest> items;

	public Long getSupplierId() {
		return supplierId;
	}

	public void setSupplierId(Long supplierId) {
		this.supplierId = supplierId;
	}

	public Instant getPurchasedDate() {
		return purchasedDate;
	}

	public void setPurchasedDate(Instant purchasedDate) {
		this.purchasedDate = purchasedDate;
	}

	public List<PurchaseItemRequest> getItems() {
		return items;
	}

	public void setItems(List<PurchaseItemRequest> items) {
		this.items = items;
	}
}
