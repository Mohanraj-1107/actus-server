package com.erp.core;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import com.erp.core.common.OrgContext;
import com.erp.core.controller.OrgController;
import com.erp.core.exception.EntityNotFoundException;

class TenantBoundaryTests {

	@AfterEach
	void clearOrgContext() {
		OrgContext.clear();
	}

	@Test
	void organizationProfileCannotBeFetchedByAnotherOrganization() {
		OrgContext.setOrgId(10L);
		OrgController controller = new OrgController(null);

		assertThrows(EntityNotFoundException.class, () -> controller.getOrgDetails(20L));
	}
}
