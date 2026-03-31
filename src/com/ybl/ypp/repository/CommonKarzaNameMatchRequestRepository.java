package com.ybl.ypp.repository;
import com.ybl.ypp.shared.domain.CommonKarzaNameMatchRequest;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;


/**
 * Spring Data  repository for the KarzaNameMatchRequest entity.
 */
@SuppressWarnings("unused")
@Repository
public interface CommonKarzaNameMatchRequestRepository extends JpaRepository<CommonKarzaNameMatchRequest, Long>, JpaSpecificationExecutor<CommonKarzaNameMatchRequest> {

	Optional<CommonKarzaNameMatchRequest> findTopByConcatNamesInAndCreatedDateAfterOrderByIdDesc(List<String> conNames, Instant createdDate);
	
	
}
