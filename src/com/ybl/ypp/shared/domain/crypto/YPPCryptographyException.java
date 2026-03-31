package com.ybl.ypp.shared.domain.crypto;

public class YPPCryptographyException extends RuntimeException {
	private static final long serialVersionUID = 8755879449424705634L;
	public YPPCryptographyException(String message, Throwable e) {
		super(message, e);
	}
}
