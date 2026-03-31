package com.ybl.ypp.repository;

import com.ybl.ypp.shared.domain.CommonPanVerificationDetails;
import com.ybl.ypp.shared.enumeration.KycOwnerType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


/**
 * Spring Data  repository for the CommonPanVerificationDetails entity.
 */
@SuppressWarnings("unused")
@Repository
public interface CommonPanVerificationDetailsRepository
		extends JpaRepository<CommonPanVerificationDetails, Long>, JpaSpecificationExecutor<CommonPanVerificationDetails> {

	Optional<CommonPanVerificationDetails> findByOwnerIdAndOwnerType(Long id, KycOwnerType kycOwnerType);

	Optional<CommonPanVerificationDetails> findTopByOwnerIdAndOwnerTypeOrderByIdDesc(Long id, KycOwnerType yesPayBiz);

	List<CommonPanVerificationDetails> findByPanNoAndOwnerIdAndOwnerType(String pan, Long id, KycOwnerType yesPayBiz);

}
