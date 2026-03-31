package com.ybl.ypp.shared.service;

import org.springframework.stereotype.Service;

import com.ybl.ypp.shared.common.logging.Logger;
import com.ybl.ypp.shared.common.logging.LoggerFactory;
import com.ybl.ypp.shared.domain.EarliestEligibleIdTracker;
import com.ybl.ypp.shared.enumeration.EarliestEligibleIdTrackerEnum;
import com.ybl.ypp.repository.*;
import java.util.Optional;
import java.time.Instant;

@Service
public class EarliestEligibleIdTrackerUtils {
	
	private final Logger log = LoggerFactory.getLogger(EarliestEligibleIdTrackerUtils.class);
	
	private final EarliestEligibleIdTrackRepository earliestEligibleIdTrackRepository;
	
	public EarliestEligibleIdTrackerUtils(EarliestEligibleIdTrackRepository earliestEligibleIdTrackRepository) {
		this.earliestEligibleIdTrackRepository = earliestEligibleIdTrackRepository;
	}
	
	
	public long findEarliestEligibleId(String tableName, String category, EarliestEligibleIdTrackerEnum subCategory) {
		try {
			log.info("Find by table name {} and category {}  and sub category {}", tableName, category, subCategory);
			Optional<EarliestEligibleIdTracker> earliestEligibleIdTrackerOpt = earliestEligibleIdTrackRepository
					.findByTableNameAndCategoryAndSubCategory(tableName, category, subCategory);
			if (!earliestEligibleIdTrackerOpt.isEmpty()) {
				return earliestEligibleIdTrackerOpt.get().getEarliestEligibleId();
			} else {
				log.info("Not found record base on {} and {} and {}", tableName, category, subCategory);
			}
		} catch (Exception e) {
			log.warn("Exception in find earliest eligible id tracker : {}", e.getMessage(), e);
		}
		return 0;
	}
	

	public void updateEarliestEligibleId(Long id, String tableName, String category,
			EarliestEligibleIdTrackerEnum subCategory,Instant transactionDate) {
		try {
		log.info("Update Earliest eligible id in table");
		Optional<EarliestEligibleIdTracker> earliestEligibleIdTrackerOpt = earliestEligibleIdTrackRepository
				.findByTableNameAndCategoryAndSubCategory(tableName, category, subCategory);
			EarliestEligibleIdTracker earliestEligibleIdTracker = earliestEligibleIdTrackerOpt.orElseGet(() -> {
				log.info("Not found record based on {} and {} and {}", tableName, category, subCategory);
				EarliestEligibleIdTracker newTracker = new EarliestEligibleIdTracker();
				newTracker.setTableName(tableName);
				newTracker.setCategory(category);
				newTracker.setSubCategory(subCategory);
				return newTracker;
			});
			earliestEligibleIdTracker.setEarliestEligibleId(id);
			earliestEligibleIdTracker.setLastModifiedDate(Instant.now());
			earliestEligibleIdTracker.setTxnDate(transactionDate);
			log.info("TransactionDate has been set with value : {}",transactionDate);
			earliestEligibleIdTrackRepository.save(earliestEligibleIdTracker);
			log.info("Updated id : {}", earliestEligibleIdTracker);
		} catch (Exception e) {
			log.warn("Exception in find earliest eligible id tracker : {}", e.getMessage(), e);
		}
	}
	
	public void updateEarliestEligibleIdAndLastId(Long id, String tableName, String category,
			EarliestEligibleIdTrackerEnum subCategory,Instant transactionDate, Long last3rdDayId, Long last7thDayId) {
		try {
		log.info("Update Earliest eligible id in table");
		Optional<EarliestEligibleIdTracker> earliestEligibleIdTrackerOpt = earliestEligibleIdTrackRepository
				.findByTableNameAndCategoryAndSubCategory(tableName, category, subCategory);
			EarliestEligibleIdTracker earliestEligibleIdTracker = earliestEligibleIdTrackerOpt.orElseGet(() -> {
				log.info("Not found record based on {} and {} and {}", tableName, category, subCategory);
				EarliestEligibleIdTracker newTracker = new EarliestEligibleIdTracker();
				newTracker.setTableName(tableName);
				newTracker.setCategory(category);
				newTracker.setSubCategory(subCategory);
				return newTracker;
			});
			earliestEligibleIdTracker.setEarliestEligibleId(id);
			earliestEligibleIdTracker.setLastModifiedDate(Instant.now());
			earliestEligibleIdTracker.setTxnDate(transactionDate);
			earliestEligibleIdTracker.setThreeDayId(last3rdDayId);
			earliestEligibleIdTracker.setSevenDayId(last7thDayId);
			log.info("TransactionDate has been set with value : {}",transactionDate);
			earliestEligibleIdTrackRepository.save(earliestEligibleIdTracker);
			log.info("Updated id : {}", earliestEligibleIdTracker);
		} catch (Exception e) {
			log.warn("Exception in find earliest eligible id tracker : {}", e.getMessage(), e);
		}
	}
	
	public EarliestEligibleIdTracker findEarliestEligibleRecord(String tableName, String category, EarliestEligibleIdTrackerEnum subCategory) {
		try {
			log.info("Find by table name {} and category {}  and sub category {}", tableName, category, subCategory);
			Optional<EarliestEligibleIdTracker> earliestEligibleIdTrackerOpt = earliestEligibleIdTrackRepository
					.findOneByTableNameAndCategoryAndSubCategory(tableName, category, subCategory);
			if (!earliestEligibleIdTrackerOpt.isEmpty()) {
				return earliestEligibleIdTrackerOpt.get();
			} else {
				log.info("Not found record base on {} and {} and {}", tableName, category, subCategory);
			}
		} catch (Exception e) {
			log.warn("Exception in find earliest eligible id tracker : {}", e.getMessage(), e);
		}
		return null;
	}
}
