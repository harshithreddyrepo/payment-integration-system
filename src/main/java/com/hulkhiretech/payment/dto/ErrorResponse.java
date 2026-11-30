package com.hulkhiretech.payment.dto;

import lombok.Data;

@Data
public class ErrorResponse {
	private final String errorCode;
	private final String errorMessage;
}
