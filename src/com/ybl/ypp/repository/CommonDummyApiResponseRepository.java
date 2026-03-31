package com.ybl.ypp.repository;

import com.ybl.ypp.shared.domain.CommonDummyApiResponse;
import com.ybl.ypp.shared.enumeration.ApiNameEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Spring Data  repository for the CommonDummyApiResponse entity.
 */
@SuppressWarnings("unused")
@Repository
public interface CommonDummyApiResponseRepository extends JpaRepository<CommonDummyApiResponse, Long> {

	Optional<CommonDummyApiResponse> findByKeyAndApiName(String key, ApiNameEnum apiNameEnum);
	
	Optional<CommonDummyApiResponse> findByKeyAndApiNameAndValue(String key, ApiNameEnum apiNameEnum, String value);
}
