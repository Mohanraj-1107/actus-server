package com.erp.core.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.erp.core.common.OrgContext;
import com.erp.core.entity.dashboard.DashboardInventoryOverviewResponse;
import com.erp.core.entity.dashboard.DashboardPurchaseOverviewResponse;
import com.erp.core.entity.dashboard.DashboardSalesOverviewResponse;
import com.erp.core.entity.dashboard.DashboardSummaryResponse;
import com.erp.core.exception.InvalidRefreshTokenException;
import com.erp.core.service.DashboardService;

@RestController
@RequestMapping("/v1/dashboard")
public class DashboardController {

	private final DashboardService dashboardService;

	public DashboardController(DashboardService dashboardService) {
		this.dashboardService = dashboardService;
	}

	private long currentOrgId() {
		Long orgId = OrgContext.getOrgId();
		if (orgId == null) {
			throw new InvalidRefreshTokenException("Access token is missing");
		}
		return orgId;
	}

	@GetMapping
	public ResponseEntity<DashboardSummaryResponse> getSummary() {
		long orgId = currentOrgId();
		return ResponseEntity.ok(dashboardService.getSummary(orgId));
	}

	@GetMapping("/sales")
	public ResponseEntity<DashboardSalesOverviewResponse> getSalesOverview() {
		long orgId = currentOrgId();
		return ResponseEntity.ok(dashboardService.getSalesOverview(orgId));
	}

	@GetMapping("/purchases")
	public ResponseEntity<DashboardPurchaseOverviewResponse> getPurchaseOverview() {
		long orgId = currentOrgId();
		return ResponseEntity.ok(dashboardService.getPurchaseOverview(orgId));
	}

	@GetMapping("/inventory")
	public ResponseEntity<DashboardInventoryOverviewResponse> getInventoryOverview() {
		long orgId = currentOrgId();
		return ResponseEntity.ok(dashboardService.getInventoryOverview(orgId));
	}
}
