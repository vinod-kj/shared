package com.ybl.ypp.shared.service;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;
import org.apache.http.client.ClientProtocolException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ybl.ypp.repository.CommonKarzaNameMatchRequestRepository;
import com.ybl.ypp.repository.CommonParameterManagementRepository;
import com.ybl.ypp.shared.domain.CommonKarzaNameMatchRequest;
import com.ybl.ypp.shared.dto.CommonKarzaResponseDto;
import com.ybl.ypp.shared.dto.CommonNsdlNameMatchResponse;
import com.ybl.ypp.shared.enumeration.OwnerTypeEnum;
import com.ybl.ypp.shared.enumeration.ParameterManagementEnum;

@Service
public abstract class NsdlNameMatchAbstractService {

	private final Logger log = LoggerFactory.getLogger(NsdlNameMatchAbstractService.class);
	private static final List<String> titles = Arrays.asList("mr", "miss", "mrs", "ms", "dr", "prof");

	private final CommonKarzaNameMatchRequestRepository karzaNameMatchRequestRepository;
	
	private final CommonParameterManagementRepository parameterManagementRepository;
	
	public abstract String callKarzaApi(CommonKarzaNameMatchRequest karzaNameMatchRequest, String type) throws Exception;

	public NsdlNameMatchAbstractService(CommonKarzaNameMatchRequestRepository karzaNameMatchRequestRepository, CommonParameterManagementRepository parameterManagementRepository) {
		this.karzaNameMatchRequestRepository = karzaNameMatchRequestRepository;
		this.parameterManagementRepository = parameterManagementRepository;
	}

	public CommonNsdlNameMatchResponse nsdlNameMatchProcess(String panFirstName, String panLastName, String nameOnCard, String nameToCompare, Long partnerId, String ownerType, Long ownerId, Boolean isNameToCompareVerified, String type) throws Exception  {
		log.info("Shared : Nsdl Name Match Process Starts With panFirstName: {}, panLastName: {}, nameOnCard: {}, nameToCompare: {}, isNameToCompareVerified: {}, entityType {}", panFirstName, panLastName, nameOnCard, nameToCompare, isNameToCompareVerified, type);
		nameToCompare = removeSalutation(nameToCompare.toLowerCase());

		String[] nameToCompareArray = nameToCompare.split(" ");
		String nameToCompareTrimmed = nameToCompare.replaceAll("[., ]", "");
		if (StringUtils.isNotBlank(nameOnCard)) {
			nameOnCard =  removeSalutation(nameOnCard.toLowerCase());
			String nameOnCardTrimmed = nameOnCard.replaceAll("[., ]", "");
			if (nameToCompareTrimmed.contains(nameOnCardTrimmed)) {
				log.info("Match Case 1");
				return new CommonNsdlNameMatchResponse(Boolean.TRUE, null);
			}
			if (isNameToCompareVerified) {
				if (StringUtils.isNotBlank(nameToCompareTrimmed) && nameOnCardTrimmed.contains(nameToCompareTrimmed)) {
					log.info("Match Case 2");
					return new CommonNsdlNameMatchResponse(Boolean.TRUE, null);
				}
			}
			String[] nameOnCardArray = nameOnCard.split(" ");
			Arrays.sort(nameToCompareArray);
			Arrays.sort(nameOnCardArray);
			if (Arrays.equals(nameToCompareArray, nameOnCardArray)) {
				log.info("Match Case 3");
				return new CommonNsdlNameMatchResponse(Boolean.TRUE, null);
			} 
			if (isNameToCompareVerified) {
				if(areAllWordsPresent(nameToCompare, nameOnCard)) {
					log.info("Match Case 8");
					return new CommonNsdlNameMatchResponse(Boolean.TRUE, null);
				}
			}
		}
		if (StringUtils.isNoneBlank(panFirstName, panLastName)) {
			if (nameToCompare.contains(panFirstName.toLowerCase()) && Arrays.stream(nameToCompareArray).anyMatch(panLastName.substring(0,1)::equalsIgnoreCase)) {
				log.info("Match Case 4");
				return new CommonNsdlNameMatchResponse(Boolean.TRUE, null);
			}
			if (nameToCompare.contains(panLastName.toLowerCase()) && Arrays.stream(nameToCompareArray).anyMatch(panFirstName.substring(0,1)::equalsIgnoreCase)) {
				log.info("Match Case 5");
				return new CommonNsdlNameMatchResponse(Boolean.TRUE, null);
			}			
		}
		if (null != panFirstName && null != panLastName) {
			String panFirstNameTrimmed = panFirstName.replaceAll("[., ]", "").toLowerCase();
			String panLastNameTrimmed = panLastName.replaceAll("[., ]", "").toLowerCase();
			if (!StringUtils.isAnyBlank(panFirstNameTrimmed,panLastNameTrimmed)) {
				if (nameToCompareTrimmed.contains(panFirstNameTrimmed) && nameToCompareTrimmed.contains(panLastNameTrimmed)) {
					log.info("Match Case 6");
					return new CommonNsdlNameMatchResponse(Boolean.TRUE, null);
				}
				if (isNameToCompareVerified && StringUtils.isNotBlank(nameToCompareTrimmed) && panFirstNameTrimmed.concat(panLastNameTrimmed).contains(nameToCompareTrimmed)) {
					log.info("Match Case 7");
					return new CommonNsdlNameMatchResponse(Boolean.TRUE, null);
				}
			}
		}
		
		String name1 = nameOnCard;
		String name2 = nameToCompare;
		
		if (StringUtils.isBlank(nameOnCard)) {
			name1 = panFirstName + " " + panLastName;
		}  

		try {
			Integer daysTillNameIntervalReverification = Integer.valueOf(parameterManagementRepository.findByName(ParameterManagementEnum.DAYS_TILL_NAME_INTERNAL_REVER.toString()).getValue());
			Instant dateBefore = Instant.now().minus(daysTillNameIntervalReverification, ChronoUnit.DAYS);
			
			List<String> concatNames = new ArrayList<String>();
			concatNames.add(name1.trim() + "_" + name2.trim());
			concatNames.add(name2.trim() + "_" + name1.trim());

			Optional<CommonKarzaNameMatchRequest> existingRecord = karzaNameMatchRequestRepository
					.findTopByConcatNamesInAndCreatedDateAfterOrderByIdDesc(concatNames, dateBefore);
			
			if(existingRecord.isPresent() && 101 == existingRecord.get().getStatusCode()) {
				CommonKarzaNameMatchRequest karzaNameMatchRequest = existingRecord.get();
				log.info("Existing KarzaNameMatchRequest found with id:{}", karzaNameMatchRequest.getId());
				
				if (karzaNameMatchRequest.isResult() && karzaNameMatchRequest.getScore().compareTo(new BigDecimal(0.65)) > 0) {
					log.info("inside success case with score :{} with flag true", karzaNameMatchRequest.getScore());
					return new CommonNsdlNameMatchResponse(Boolean.TRUE, karzaNameMatchRequest.getScore());
				} else {
					log.info("inside failure case with score :{} with flag false", karzaNameMatchRequest.getScore());
					return new CommonNsdlNameMatchResponse(Boolean.FALSE, karzaNameMatchRequest.getScore());
				}
			}
		} catch (Exception e) {
			log.error("Exception while checking existing record {}", e.getMessage(), e);
		}
		
		CommonKarzaNameMatchRequest karzaNameMatchRequest = createKarzaNameMatchRequest(name1, name2, partnerId, ownerType, ownerId, type);
		try {
			String response = callKarzaApi(karzaNameMatchRequest, type);
			if (null != response) {
				log.info("karzaNameMatchResponse  {}", response);
				CommonKarzaResponseDto dmtResponseDTO = new ObjectMapper().readValue(response, CommonKarzaResponseDto.class);
				if (null != dmtResponseDTO) {
					karzaNameMatchRequest.setStatusCode(StringUtils.isNotBlank(dmtResponseDTO.getStatusCode()) ? Integer.valueOf(dmtResponseDTO.getStatusCode()) 
							: (StringUtils.isNotBlank(dmtResponseDTO.getStatus()) ? Integer.valueOf(dmtResponseDTO.getStatus()) : null));
					karzaNameMatchRequest.setResponseData(response);
					karzaNameMatchRequest.setRequestId(dmtResponseDTO.getRequestId());
					karzaNameMatchRequest.setEntityType(type);
					karzaNameMatchRequestRepository.save(karzaNameMatchRequest);
					if (null != dmtResponseDTO.getResult() && null != dmtResponseDTO.getResult().getScore()) {
						karzaNameMatchRequest.setScore(new BigDecimal(dmtResponseDTO.getResult().getScore()));
						if(null != dmtResponseDTO.getResult().getResult())
							karzaNameMatchRequest.setResult(Boolean.valueOf(dmtResponseDTO.getResult().getResult()));
						karzaNameMatchRequestRepository.save(karzaNameMatchRequest);
						if (null != dmtResponseDTO.getResult().getResult() && dmtResponseDTO.getResult().getResult().equalsIgnoreCase("True")
								&& new BigDecimal(dmtResponseDTO.getResult().getScore()).compareTo(new BigDecimal(0.65)) > 0) {
							return new CommonNsdlNameMatchResponse(Boolean.TRUE, new BigDecimal(dmtResponseDTO.getResult().getScore()));
						} else {
							return new CommonNsdlNameMatchResponse(Boolean.FALSE, new BigDecimal(dmtResponseDTO.getResult().getScore()));
						}
					}	
				}
			}
		} catch (org.apache.http.conn.ConnectTimeoutException r) {
			log.error("ConnectTimeoutException cought {}", r.getMessage());
			karzaNameMatchRequest.setStatusCode(999);
			karzaNameMatchRequest.setResponseData("Timeout");
			karzaNameMatchRequest.setEntityType(type);
			karzaNameMatchRequestRepository.save(karzaNameMatchRequest);
			return new CommonNsdlNameMatchResponse(Boolean.FALSE, null);
		} catch (ClientProtocolException p) {
			log.info("ClientProtocolException cought {}", p.getMessage());
			String statusCode = p.getMessage().substring(p.getMessage().length() - 3);
			karzaNameMatchRequest.setStatusCode(Integer.valueOf(statusCode));
			karzaNameMatchRequest.setEntityType(type);
			karzaNameMatchRequestRepository.save(karzaNameMatchRequest);
			return new CommonNsdlNameMatchResponse(Boolean.FALSE, null);
		}
		return new CommonNsdlNameMatchResponse(Boolean.FALSE, null);
	}

	private CommonKarzaNameMatchRequest createKarzaNameMatchRequest(String nameOnCard, String nameToCompare, Long partnerId, String ownerType, Long ownerId, String type) {
		CommonKarzaNameMatchRequest karzaNameMatchRequest = new CommonKarzaNameMatchRequest();
		karzaNameMatchRequest.setName1(nameOnCard);
		karzaNameMatchRequest.setName2(nameToCompare);
		karzaNameMatchRequest.setOwnerType(OwnerTypeEnum.valueOf(ownerType));
		karzaNameMatchRequest.setOwnerId(ownerId);
		karzaNameMatchRequest.setPartnerId(partnerId);
		karzaNameMatchRequest.setEntityType(type);
		karzaNameMatchRequest.setConcatNames(nameOnCard.trim() + "_" + nameToCompare.trim());
		return karzaNameMatchRequestRepository.save(karzaNameMatchRequest);	
	}
	
	private  String removeSalutation(String name) {
		String[] nameToCompareArray = name.split(" ");
		String firstWord = nameToCompareArray[0].replaceAll("[., /]", "");
		if(titles.contains(firstWord)) {
			name = name.replaceFirst(nameToCompareArray[0] , "").trim();
		}
		log.info("name after removing salutation: {}", name);
		return name;
	}
	
	public  boolean areAllWordsPresent(String nameToCompare, String nameOnCard) {
		List<String> compareWords = Arrays.asList(nameToCompare.split("\\s+"));
		List<String> cardWords = Arrays.asList(nameOnCard.split("\\s+"));
		log.info("nameToCompare all word: {}", compareWords);
		log.info("nameOnCard all word: {}", cardWords);
		return cardWords.stream().allMatch(compareWords::contains) || compareWords.stream().allMatch(cardWords::contains);
	}

}
