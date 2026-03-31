package com.ybl.ypp.shared.service;

import com.ybl.ypp.repository.CommonCounterRepository;
import com.ybl.ypp.shared.exceptions.PurposeNotFoundException;
import com.ybl.ypp.shared.exceptions.SequenceLimitExceededException;
import com.ybl.ypp.shared.mapper.CommonCounterSetupMapper;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;


import java.sql.SQLException;

/**
 * Service Implementation for managing {@link CommonCounterSetup}.
 */
@Service
@Transactional(propagation = Propagation.REQUIRES_NEW)
public class CommonCounterService {

    private final Logger log = LoggerFactory.getLogger(CommonCounterService.class);

    private final CommonCounterRepository commonCounterSetupRepository;

    private final CommonCounterSetupMapper commonCounterSetupMapper;

    public CommonCounterService(CommonCounterRepository commonCounterSetupRepository, CommonCounterSetupMapper commonCounterSetupMapper) {
        this.commonCounterSetupRepository = commonCounterSetupRepository;
        this.commonCounterSetupMapper = commonCounterSetupMapper;
    }
    
    public String getCounterValue(String purpose) {
    	log.info("get counter value for purpose: {}", purpose);
    	String counterValue = null;
    	try {
    		counterValue = commonCounterSetupRepository.counterGenerator(purpose);
    	}catch(Exception ex) {
			if (ex.getCause().getCause() instanceof SQLException) {
	            SQLException e = (SQLException) ex.getCause().getCause();
	            if(e.getErrorCode() == 52000)
	            	throw new PurposeNotFoundException(e.getMessage(),e.getCause());
	            else if(e.getErrorCode() == 52001)
	            	throw new SequenceLimitExceededException(e.getMessage(),e.getCause());
		    } else {
		    	log.error("Exception while calling getCounterValue {}",ex.getCause().getCause());
		    }
			
    	}
    	return counterValue;
    }
    
    
}
