package com.hulkhiretech.payment.constant;

import org.springframework.http.HttpStatus;

public enum ErrorCodeEnum {
	UNEXPECTED_ERROR("10000", "Please try again after some time.", HttpStatus.INTERNAL_SERVER_ERROR),
	DATA_MUST_NOT_BE_NULL("10002", "Data must not be null.", HttpStatus.BAD_REQUEST),
	INVALID_HMAC_SIGNATURE("10003", "Invalid HMAC signature.", HttpStatus.UNAUTHORIZED),
	HMAC_GENERATION_FAILED("10004", "Unable to generate HMAC-SHA256 signature.", HttpStatus.INTERNAL_SERVER_ERROR),
	PAYMENT_SIGNATURE_NOT_CONFIGURED(
			"10005",
			"Payment signature is not configured.",
			HttpStatus.INTERNAL_SERVER_ERROR),
	UNKNOWN_VALIDATOR("10006", "Configured validator is not recognized.", HttpStatus.INTERNAL_SERVER_ERROR),
	DUPLICATE_TRANSACTION_REFERENCE(
			"10007",
			"Duplicate transaction - Transaction has already processed",
			HttpStatus.CONFLICT);

	private final String errorCode;
	private final String errorMessage;
	private final HttpStatus httpStatus;

	ErrorCodeEnum(String errorCode, String errorMessage, HttpStatus httpStatus) {
		this.errorCode = errorCode;
		this.errorMessage = errorMessage;
		this.httpStatus = httpStatus;
	}

	public String getErrorCode() {
		return errorCode;
	}

	public String getErrorMessage() {
		return errorMessage;
	}

	public HttpStatus getHttpStatus() {
		return httpStatus;
	}
}
