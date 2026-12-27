package com.erp.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.erp.core.entity.dashboard.DashboardInventoryOverviewResponse;
import com.erp.core.repository.CustomerRepo;
import com.erp.core.repository.InventoryRepo;
import com.erp.core.repository.ProductRepo;
import com.erp.core.repository.PurchaseRepo;
import com.erp.core.repository.SaleRepo;
import com.erp.core.repository.SupplierRepo;
import com.erp.core.service.DashboardService;

class DashboardInventoryTests {

	@Test
	void totalStockItemsCountsInventoryRecordsWithoutDoubleCountingLowStock() {
		ProductRepo productRepo = mock(ProductRepo.class);
		CustomerRepo customerRepo = mock(CustomerRepo.class);
		SupplierRepo supplierRepo = mock(SupplierRepo.class);
		InventoryRepo inventoryRepo = mock(InventoryRepo.class);
		PurchaseRepo purchaseRepo = mock(PurchaseRepo.class);
		SaleRepo saleRepo = mock(SaleRepo.class);

		when(inventoryRepo.countByOrg_OrgId(10L)).thenReturn(8L);
		when(inventoryRepo.countByOrg_OrgIdAndQuantityLessThanEqual(10L, 0.0)).thenReturn(2L);
		when(inventoryRepo.findLowStock(10L)).thenReturn(List.of());

		DashboardService service = new DashboardService(
				productRepo, customerRepo, supplierRepo, inventoryRepo, purchaseRepo, saleRepo);
		DashboardInventoryOverviewResponse result = service.getInventoryOverview(10L);

		assertEquals(8L, result.totalStockItems());
		assertEquals(0L, result.lowStockCount());
		assertEquals(2L, result.outOfStockCount());
	}
}
