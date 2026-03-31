package com.ybl.ypp.repository;
import java.math.BigDecimal;

import org.springframework.data.jpa.repository.*;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.query.Param;

import com.ybl.ypp.shared.domain.CommonCounterConfiguration;

/**
 * Spring Data  repository for the CommonCounterSetup entity.
 */
@SuppressWarnings("unused")
@Repository
public interface CommonCounterRepository extends JpaRepository<CommonCounterConfiguration, Long>, JpaSpecificationExecutor<CommonCounterConfiguration> {

//	@Query(nativeQuery = true, value = "call unique_counter_get(:purpose);")
//    String counterGenerator(@Param("purpose") String purpose);
    
    @Procedure(procedureName = "unique_counter_get", outputParameterName = "counter_value")
	String counterGenerator(@Param("purpose") String purpose);
 
}