package com.ybl.ypp.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.ybl.ypp.shared.domain.ErrorCodeMessageMaster;

import java.util.Optional;


/**
 * Spring Data  repository for the ErrorCodeMessageMaster entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ErrorCodeMessageMasterRepository extends JpaRepository<ErrorCodeMessageMaster, Long>, JpaSpecificationExecutor<ErrorCodeMessageMaster> {
    public Optional<ErrorCodeMessageMaster> findByWrapperIdAndCoreApiIdAndYppErrorCode(String wrapperId, String coreApiId, String yppErrorCode);
    public Optional<ErrorCodeMessageMaster> findByWrapperIdAndCoreApiIdAndCoreApiErrorCode(String wrapperId, String coreApiId, String coreApiErrorCode);
	public Optional<ErrorCodeMessageMaster> findByWrapperIdAndYppErrorCode(String wrapperId, String yppErrorCode);
	public Optional<ErrorCodeMessageMaster> findByWrapperIdAndCoreApiIdAndYppErrorCodeAndCoreApiErrorCode(
			String wrapperId, String coreApiId, String yppErrorCode, String coreApiErrorCode);
}
