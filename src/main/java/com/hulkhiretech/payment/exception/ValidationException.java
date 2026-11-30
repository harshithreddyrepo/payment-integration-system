package com.hulkhiretech.payment.exception;

import org.springframework.http.HttpStatus;

import com.hulkhiretech.payment.constant.ErrorCodeEnum;

public class ValidationException extends RuntimeException {

	private final ErrorCodeEnum errorCodeEnum;

	public ValidationException(ErrorCodeEnum errorCodeEnum) {
		super(errorCodeEnum.getErrorMessage());
		this.errorCodeEnum = errorCodeEnum;
	}

	public ValidationException(ErrorCodeEnum errorCodeEnum, Throwable cause) {
		super(errorCodeEnum.getErrorMessage(), cause);
		this.errorCodeEnum = errorCodeEnum;
	}

	public String getErrorCode() {
		return errorCodeEnum.getErrorCode();
	}

	public String getErrorMessage() {
		return errorCodeEnum.getErrorMessage();
	}

	public HttpStatus getHttpStatus() {
		return errorCodeEnum.getHttpStatus();
	}
}
