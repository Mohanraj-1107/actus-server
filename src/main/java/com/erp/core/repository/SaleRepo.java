package com.erp.core.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.erp.core.entity.sale.Sale;
import com.erp.core.entity.sale.SalesStatus;

@Repository
public interface SaleRepo extends JpaRepository<Sale, Long> {

	Optional<Sale> findByOrg_OrgIdAndSaleId(Long orgId, Long saleId);

	Page<Sale> findAllByOrg_OrgId(Long orgId, Pageable pageable);

	List<Sale> findByOrg_OrgId(Long orgId);

	Long countByOrg_OrgIdAndStatus(Long orgId, SalesStatus status);

	@Query("select coalesce(sum(s.totalAmount), 0) from Sale s where s.org.orgId = :orgId and s.status = :status")
	Double sumTotalAmountByOrgAndStatus(@Param("orgId") Long orgId, @Param("status") SalesStatus status);

	@Query("select coalesce(sum(s.totalTaxAmount), 0) from Sale s where s.org.orgId = :orgId and s.status = :status")
	Double sumTaxAmountByOrgAndStatus(@Param("orgId") Long orgId, @Param("status") SalesStatus status);
}
