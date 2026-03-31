package com.ybl.ypp.repository;
import com.ybl.ypp.shared.enumeration.HolidayMasterTypeEnum;
import com.ybl.ypp.shared.enumeration.HolidayMasterStatusEnum;
import com.ybl.ypp.shared.domain.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;


/**
 * Spring Data  repository for the HolidayMaster entity.
 */
@SuppressWarnings("unused")
@Repository
public interface CommonHolidayMasterRepository extends JpaRepository<CommonHolidayMaster, Long>, JpaSpecificationExecutor<CommonHolidayMaster> {
	
	Boolean existsByYearAndTypeAndDate(String year, HolidayMasterTypeEnum type, String date);
	
	Boolean existsByTypeAndStatusAndDate(HolidayMasterTypeEnum type, HolidayMasterStatusEnum status, String date);

}
