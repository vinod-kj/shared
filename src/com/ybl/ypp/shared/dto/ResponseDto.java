package com.ybl.ypp.shared.dto;

public class ResponseDto {

	private String body;

	public ResponseDto(String body) {
		super();
		this.body = body;
	}

	public String getBody() {
		return body;
	}

	public void setBody(String body) {
		this.body = body;
	}

	@Override
	public String toString() {
		return "ResponseDto [body=" + body + "]";
	}
	
	
}
