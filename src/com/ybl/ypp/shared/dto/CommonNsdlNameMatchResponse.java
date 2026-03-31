package com.ybl.ypp.shared.dto;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ybl.ypp.shared.domain.CommonKarzaNameMatchRequest;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CommonNsdlNameMatchResponse {

	private Boolean match = Boolean.FALSE;

	private BigDecimal karzaScore;

	private String matchCase;

	private CommonKarzaNameMatchRequest karzaNameMatchRequest;

	public CommonNsdlNameMatchResponse() {

	}

	public CommonNsdlNameMatchResponse(Boolean match, BigDecimal karzaScore) {
		this.match = match;
		this.karzaScore = karzaScore;
	}

	public CommonNsdlNameMatchResponse(Boolean match, BigDecimal karzaScore, CommonKarzaNameMatchRequest karzaNameMatchRequest) {
		this.match = match;
		this.karzaScore = karzaScore;
		this.karzaNameMatchRequest = karzaNameMatchRequest;
	}

	public CommonNsdlNameMatchResponse(Boolean match, BigDecimal karzaScore, String matchCase) {
		this.match = match;
		this.karzaScore = karzaScore;
		this.matchCase = matchCase;
	}

	public Boolean getMatch() {
		return match;
	}

	public void setMatch(Boolean match) {
		this.match = match;
	}

	public BigDecimal getKarzaScore() {
		return karzaScore;
	}

	public void setKarzaScore(BigDecimal karzaScore) {
		this.karzaScore = karzaScore;
	}

	public CommonKarzaNameMatchRequest getKarzaNameMatchRequest() {
		return karzaNameMatchRequest;
	}

	public void setKarzaNameMatchRequest(CommonKarzaNameMatchRequest karzaNameMatchRequest) {
		this.karzaNameMatchRequest = karzaNameMatchRequest;
	}

	public String getMatchCase() {
		return matchCase;
	}

	public void setMatchCase(String matchCase) {
		this.matchCase = matchCase;
	}

	@Override
	public String toString() {
		return "NsdlNameMatchResponse [match=" + match + ", karzaScore=" + karzaScore + "]";
	}

}