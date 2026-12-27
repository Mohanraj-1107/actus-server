package com.erp.core.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.erp.core.entity.common.RefreshToken;
import jakarta.persistence.LockModeType;

@Repository
public interface RefreshTokenRepo extends JpaRepository<RefreshToken, Long> {

	Optional<RefreshToken> findByTokenHash(String tokenHash);

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("select token from RefreshToken token where token.tokenHash = :tokenHash")
	Optional<RefreshToken> findForUpdateByTokenHash(@Param("tokenHash") String tokenHash);

	List<RefreshToken> findAllByFamilyId(String familyId);

	List<RefreshToken> findAllByOrg_OrgId(Long orgId);
}
