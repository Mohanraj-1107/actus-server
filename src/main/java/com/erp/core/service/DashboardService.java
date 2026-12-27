package com.erp.core.service;

import java.time.Instant;
import java.util.List;
import org.springframework.stereotype.Service;
import com.erp.core.entity.dashboard.DashboardInventoryOverviewResponse;
import com.erp.core.entity.dashboard.DashboardPurchaseOverviewResponse;
import com.erp.core.entity.dashboard.DashboardSalesOverviewResponse;
import com.erp.core.entity.dashboard.DashboardSummaryResponse;
import com.erp.core.entity.dashboard.LowStockProductResponse;
import com.erp.core.entity.dashboard.StatusCountResponse;
import com.erp.core.entity.purchase.PurchaseStatus;
import com.erp.core.entity.sale.SalesStatus;
import com.erp.core.repository.CustomerRepo;
import com.erp.core.repository.InventoryRepo;
import com.erp.core.repository.ProductRepo;
import com.erp.core.repository.PurchaseRepo;
import com.erp.core.repository.SaleRepo;
import com.erp.core.repository.SupplierRepo;

@Service
public class DashboardService {

	private final ProductRepo productRepo;
	private final CustomerRepo customerRepo;
	private final SupplierRepo supplierRepo;
	private final InventoryRepo inventoryRepo;
	private final PurchaseRepo purchaseRepo;
	private final SaleRepo saleRepo;

	public DashboardService(ProductRepo productRepo,
			CustomerRepo customerRepo,
			SupplierRepo supplierRepo,
			InventoryRepo inventoryRepo,
			PurchaseRepo purchaseRepo,
			SaleRepo saleRepo) {
		this.productRepo = productRepo;
		this.customerRepo = customerRepo;
		this.supplierRepo = supplierRepo;
		this.inventoryRepo = inventoryRepo;
		this.purchaseRepo = purchaseRepo;
		this.saleRepo = saleRepo;
	}

	public DashboardSummaryResponse getSummary(long orgId) {
		long totalProducts = asLong(productRepo.countByOrg_OrgId(orgId));
		long totalCustomers = asLong(customerRepo.countByOrg_OrgId(orgId));
		long totalSuppliers = asLong(supplierRepo.countByOrg_OrgId(orgId));
		long lowStockCount = asLong(inventoryRepo.countLowStock(orgId));
		long outOfStockCount = asLong(inventoryRepo.countByOrg_OrgIdAndQuantityLessThanEqual(orgId, 0.0));

		long completedSalesCount = asLong(saleRepo.countByOrg_OrgIdAndStatus(orgId, SalesStatus.COMPLETED));
		double totalRevenue = asDouble(saleRepo.sumTotalAmountByOrgAndStatus(orgId, SalesStatus.COMPLETED));

		long completedPurchaseCount = asLong(purchaseRepo.countByOrg_OrgIdAndStatus(orgId, PurchaseStatus.COMPLETED));
		double totalPurchaseSpend = asDouble(purchaseRepo.sumTotalAmountByOrgAndStatus(orgId, PurchaseStatus.COMPLETED));

		return new DashboardSummaryResponse(
				totalProducts,
				totalCustomers,
				totalSuppliers,
				lowStockCount,
				outOfStockCount,
				completedSalesCount,
				totalRevenue,
				completedPurchaseCount,
				totalPurchaseSpend,
				Instant.now()
		);
	}

	public DashboardSalesOverviewResponse getSalesOverview(long orgId) {
		long draft = asLong(saleRepo.countByOrg_OrgIdAndStatus(orgId, SalesStatus.DRAFT));
		long completed = asLong(saleRepo.countByOrg_OrgIdAndStatus(orgId, SalesStatus.COMPLETED));
		long cancelled = asLong(saleRepo.countByOrg_OrgIdAndStatus(orgId, SalesStatus.CANCELLED));

		double totalRevenue = asDouble(saleRepo.sumTotalAmountByOrgAndStatus(orgId, SalesStatus.COMPLETED));
		double totalTax = asDouble(saleRepo.sumTaxAmountByOrgAndStatus(orgId, SalesStatus.COMPLETED));

		double draftAmount = asDouble(saleRepo.sumTotalAmountByOrgAndStatus(orgId, SalesStatus.DRAFT));
		double completedAmount = asDouble(saleRepo.sumTotalAmountByOrgAndStatus(orgId, SalesStatus.COMPLETED));
		double cancelledAmount = asDouble(saleRepo.sumTotalAmountByOrgAndStatus(orgId, SalesStatus.CANCELLED));

		List<StatusCountResponse> salesByStatus = List.of(
				new StatusCountResponse("DRAFT", draft, draftAmount),
				new StatusCountResponse("COMPLETED", completed, completedAmount),
				new StatusCountResponse("CANCELLED", cancelled, cancelledAmount)
		);

		return new DashboardSalesOverviewResponse(
				draft + completed + cancelled,
				draft,
				completed,
				cancelled,
				totalRevenue,
				totalTax,
				salesByStatus
		);
	}

	public DashboardPurchaseOverviewResponse getPurchaseOverview(long orgId) {
		long draft = asLong(purchaseRepo.countByOrg_OrgIdAndStatus(orgId, PurchaseStatus.DRAFT));
		long completed = asLong(purchaseRepo.countByOrg_OrgIdAndStatus(orgId, PurchaseStatus.COMPLETED));
		long cancelled = asLong(purchaseRepo.countByOrg_OrgIdAndStatus(orgId, PurchaseStatus.CANCELLED));

		double totalSpend = asDouble(purchaseRepo.sumTotalAmountByOrgAndStatus(orgId, PurchaseStatus.COMPLETED));
		double totalTax = asDouble(purchaseRepo.sumTaxAmountByOrgAndStatus(orgId, PurchaseStatus.COMPLETED));

		double draftAmount = asDouble(purchaseRepo.sumTotalAmountByOrgAndStatus(orgId, PurchaseStatus.DRAFT));
		double completedAmount = asDouble(purchaseRepo.sumTotalAmountByOrgAndStatus(orgId, PurchaseStatus.COMPLETED));
		double cancelledAmount = asDouble(purchaseRepo.sumTotalAmountByOrgAndStatus(orgId, PurchaseStatus.CANCELLED));

		List<StatusCountResponse> purchasesByStatus = List.of(
				new StatusCountResponse("DRAFT", draft, draftAmount),
				new StatusCountResponse("COMPLETED", completed, completedAmount),
				new StatusCountResponse("CANCELLED", cancelled, cancelledAmount)
		);

		return new DashboardPurchaseOverviewResponse(
				draft + completed + cancelled,
				draft,
				completed,
				cancelled,
				totalSpend,
				totalTax,
				purchasesByStatus
		);
	}

	public DashboardInventoryOverviewResponse getInventoryOverview(long orgId) {
		List<com.erp.core.entity.inventory.Inventory> lowStock = inventoryRepo.findLowStock(orgId);
		long lowStockCount = lowStock.size();
		long outOfStockCount = asLong(inventoryRepo.countByOrg_OrgIdAndQuantityLessThanEqual(orgId, 0.0));

		List<LowStockProductResponse> lowStockProducts = lowStock.stream()
				.map(inventory -> new LowStockProductResponse(
						inventory.getProduct().getProductId(),
						inventory.getProduct().getProductName(),
						inventory.getQuantity(),
						inventory.getProduct().getMinimumStock()
				))
				.toList();

		return new DashboardInventoryOverviewResponse(
				asLong(inventoryRepo.countByOrg_OrgId(orgId)),
				lowStockCount,
				outOfStockCount,
				lowStockProducts
		);
	}

	private static long asLong(Long value) {
		return value == null ? 0L : value;
	}

	private static double asDouble(Double value) {
		return value == null ? 0.0 : value;
	}
}
