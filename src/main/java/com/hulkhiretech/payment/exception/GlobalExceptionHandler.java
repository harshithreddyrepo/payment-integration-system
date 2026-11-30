package com.hulkhiretech.payment.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.hulkhiretech.payment.constant.ErrorCodeEnum;
import com.hulkhiretech.payment.dto.ErrorResponse;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ValidationException.class)
	public ResponseEntity<ErrorResponse> handleValidationException(ValidationException exception) {
		ErrorResponse errorResponse = new ErrorResponse(
				exception.getErrorCode(),
				exception.getErrorMessage());

		return ResponseEntity
				.status(exception.getHttpStatus())
				.body(errorResponse);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handleGenericException(Exception exception) {
		log.error("Unexpected exception while processing request", exception);

		ErrorCodeEnum errorCode = ErrorCodeEnum.UNEXPECTED_ERROR;
		ErrorResponse errorResponse = new ErrorResponse(
				errorCode.getErrorCode(),
				errorCode.getErrorMessage());

		return ResponseEntity
				.status(errorCode.getHttpStatus())
				.body(errorResponse);
	}
}
