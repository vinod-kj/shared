package com.ybl.ypp.repository;
import com.ybl.ypp.shared.constants.RedisKeyConstants;
import com.ybl.ypp.shared.domain.CommonParameterManagement;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

/**
 * Spring Data  repository for the AppSetting entity.
 */
@SuppressWarnings("unused")
@Repository
public interface CommonParameterManagementRepository extends JpaRepository<CommonParameterManagement, Long>,
    JpaSpecificationExecutor<CommonParameterManagement> {

    CommonParameterManagement findByName(String string);

}
