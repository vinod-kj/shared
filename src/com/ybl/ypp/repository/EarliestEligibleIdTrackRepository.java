package com.ybl.ypp.repository;
import com.ybl.ypp.shared.domain.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import com.ybl.ypp.shared.domain.*;
import com.ybl.ypp.shared.enumeration.EarliestEligibleIdTrackerEnum;
import java.util.Optional;


/**
 * Spring Data  repository for the EarliestEligibleIdTracker entity.
 */
@SuppressWarnings("unused")
@Repository
public interface EarliestEligibleIdTrackRepository extends JpaRepository<EarliestEligibleIdTracker, Long> {
	
	/**
	 * @deprecated Use findOneByTableNameAndCategoryAndSubCategory instead
	 */
	@Deprecated	
	Optional<EarliestEligibleIdTracker> findByTableNameAndCategoryAndSubCategory(String tableName , String category , EarliestEligibleIdTrackerEnum subCategory);
 
	Optional<EarliestEligibleIdTracker> findOneByTableNameAndCategoryAndSubCategory(String tableName , String category , EarliestEligibleIdTrackerEnum subCategory);
}
