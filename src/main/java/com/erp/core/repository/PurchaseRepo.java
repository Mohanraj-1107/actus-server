package com.erp.core.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.erp.core.entity.purchase.Purchase;
import com.erp.core.entity.purchase.PurchaseStatus;

@Repository
public interface PurchaseRepo extends JpaRepository<Purchase, Long> {

	Optional<Purchase> findByOrg_OrgIdAndPurchaseId(Long orgId, Long purchaseId);

	Page<Purchase> findAllByOrg_OrgId(Long orgId, Pageable pageable);

	List<Purchase> findByOrg_OrgId(Long orgId);

	Long countByOrg_OrgIdAndStatus(Long orgId, PurchaseStatus status);

	@Query("select coalesce(sum(p.totalAmount), 0) from Purchase p where p.org.orgId = :orgId and p.status = :status")
	Double sumTotalAmountByOrgAndStatus(@Param("orgId") Long orgId, @Param("status") PurchaseStatus status);

	@Query("select coalesce(sum(p.totalTaxAmount), 0) from Purchase p where p.org.orgId = :orgId and p.status = :status")
	Double sumTaxAmountByOrgAndStatus(@Param("orgId") Long orgId, @Param("status") PurchaseStatus status);
}
