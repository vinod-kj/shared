package com.ybl.ypp.shared.repository;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.ybl.ypp.shared.constants.Constants;
import com.ybl.ypp.shared.domain.ErrorCodeMessageMaster;
import com.ybl.ypp.shared.dto.ErrorCodeMessageMasterDTO;
import com.ybl.ypp.shared.mapper.ErrorCodeMessageMasterMapper;
import com.ybl.ypp.repository.ErrorCodeMessageMasterRepository;

@Service
public class YppErrorRepository {
	private final Logger log = LoggerFactory.getLogger(YppErrorRepository.class);

	private final ErrorCodeMessageMasterRepository errorCodeMessageMasterRepository;

	private final ErrorCodeMessageMasterMapper errorCodeMessageMasterMapper;

	public static final String ERROR_CODE_CACHE = "errorCodeCache";

	public YppErrorRepository(ErrorCodeMessageMasterRepository errorCodeMessageMasterRepository, ErrorCodeMessageMasterMapper errorCodeMessageMasterMapper) {
		this.errorCodeMessageMasterRepository = errorCodeMessageMasterRepository;
		this.errorCodeMessageMasterMapper = errorCodeMessageMasterMapper;
	}

	@Cacheable(value = YppErrorRepository.ERROR_CODE_CACHE, keyGenerator="errorCodeKeyGenerator")
    public Optional<ErrorCodeMessageMasterDTO> findByKey(String wrapperId, String coreApiId, String errorCode) {
		log.info("Inside findByKey to fetch data from database and put into cache.");
		Optional<ErrorCodeMessageMaster> errorCodeMessageMaster = Optional.empty();
		errorCodeMessageMaster = coreApiId.equalsIgnoreCase(Constants.YPP_API_ERROR_CODE) ?
				errorCodeMessageMasterRepository.findByWrapperIdAndCoreApiIdAndYppErrorCode(wrapperId,coreApiId,errorCode) :
				errorCodeMessageMasterRepository.findByWrapperIdAndCoreApiIdAndCoreApiErrorCode(wrapperId,coreApiId,errorCode);
		log.debug("For a given key data isPresent in database: {}",errorCodeMessageMaster.isPresent());
		return Optional.ofNullable(errorCodeMessageMaster.isPresent() ? errorCodeMessageMasterMapper.toDto(errorCodeMessageMaster.get()): null);
    }

}
