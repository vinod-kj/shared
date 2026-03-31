package com.ybl.ypp.repository;
import com.ybl.ypp.shared.domain.CommonSmsTemplate;
import com.ybl.ypp.shared.enumeration.PurposeEnum;

import java.util.Optional;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;


/**
 * Spring Data  repository for the SmsTemplate entity.
 */
@SuppressWarnings("unused")
@Repository
public interface CommonSmsTemplateRepository extends JpaRepository<CommonSmsTemplate, Long>, JpaSpecificationExecutor<CommonSmsTemplate> {

	Optional<CommonSmsTemplate> findByPurpose(PurposeEnum purpose);

}
