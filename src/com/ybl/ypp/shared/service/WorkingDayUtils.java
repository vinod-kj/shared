package com.ybl.ypp.shared.service;

import java.util.Collections;
import java.util.Enumeration;
import java.util.ResourceBundle;
//Use this editor to write, compile and run your Java code online
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import com.ybl.ypp.shared.exceptions.BadRequestAlertException;
import java.time.temporal.ChronoUnit;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ybl.ypp.repository.CommonHolidayMasterRepository;
import com.ybl.ypp.shared.common.logging.Logger;
import com.ybl.ypp.shared.dto.CommonHolidayMasterDTO;
import com.ybl.ypp.shared.enumeration.HolidayMasterStatusEnum;

@Service
@Transactional
public class WorkingDayUtils {

	private final CommonHolidayMasterRepository commonHolidayMasterRepository;

	public WorkingDayUtils(CommonHolidayMasterRepository commonHolidayMasterRepository) {
		this.commonHolidayMasterRepository = commonHolidayMasterRepository;
	}

	public Boolean isWorkingDay(CommonHolidayMasterDTO commonHolidayMaster) {
		//to do add validation for date
		if(!verifyDate(commonHolidayMaster.getDate())) {
            throw new BadRequestAlertException("Invalid Date Formate date formate should be DD-MM-yyyy", "HolidayMaster", "InvalidDateFormate");
		}
		boolean isPresent = commonHolidayMasterRepository.existsByTypeAndStatusAndDate(commonHolidayMaster.getType(), HolidayMasterStatusEnum.ACTIVE,
				commonHolidayMaster.getDate());
		return !isPresent;

	}

	public String lastWorkingDay(CommonHolidayMasterDTO commonHolidayMaster) {
		if (isWorkingDay(commonHolidayMaster)) {
			return commonHolidayMaster.getDate();
		}
		do {
			DateTimeFormatter pattern = DateTimeFormatter.ofPattern("dd-MM-yyyy");
			LocalDate date = LocalDate.parse(commonHolidayMaster.getDate(), pattern).minus(1, ChronoUnit.DAYS);
			String formattedDate = date.format(pattern);
			commonHolidayMaster.setDate(formattedDate);
		} while (!isWorkingDay(commonHolidayMaster));
		return commonHolidayMaster.getDate();
	}
	
	 public Boolean verifyDate(String date) {
			try {
				DateTimeFormatter pattern = DateTimeFormatter.ofPattern("dd-MM-yyyy");
				LocalDate.parse(date, pattern);
				return true;
			} catch (Exception e) {
				return false;
			}
		}

}
