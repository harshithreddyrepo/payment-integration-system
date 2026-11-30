package com.hulkhiretech.payment.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import com.hulkhiretech.payment.constant.ErrorCodeEnum;
import com.hulkhiretech.payment.exception.ValidationException;
import com.hulkhiretech.payment.service.interfaces.HmacSHA256;
import com.hulkhiretech.payment.service.impl.HmacSHA256Impl;

class HmacSHA256UtilTest {

	@Test
	void generatesHmacSha256AsBase64() {
		String data = "what do ya want for nothing?";
		HmacSHA256 hmacSHA256Util = new HmacSHA256Impl("Jefe");

		String signature = hmacSHA256Util.generateHmacSignature(data);

		assertEquals("W9zBRr9gdU5qBCQmCJV1x1oAPwidJzmDnexYuWTsOEM=", signature);
	}

	@Test
	void allowsEmptyData() {
		HmacSHA256 hmacSHA256Util = new HmacSHA256Impl("Jefe");
		String signature = hmacSHA256Util.generateHmacSignature("");

		assertEquals("kjWYym1krypdunnc0CGooP5cX1V1Ga2q8K1TLUUG3TA=", signature);
	}

	@Test
	void rejectsNullData() {
		HmacSHA256 hmacSHA256Util = new HmacSHA256Impl("test-secret");
		ValidationException exception = assertThrows(ValidationException.class,
				() -> hmacSHA256Util.generateHmacSignature(null));
		assertEquals(ErrorCodeEnum.DATA_MUST_NOT_BE_NULL.getErrorCode(), exception.getErrorCode());
		assertEquals(ErrorCodeEnum.DATA_MUST_NOT_BE_NULL.getErrorMessage(), exception.getErrorMessage());
		assertEquals(ErrorCodeEnum.DATA_MUST_NOT_BE_NULL.getHttpStatus(), exception.getHttpStatus());
	}

	@Test
	void rejectsMissingSigningSecretAsServerError() {
		ValidationException exception = assertThrows(
				ValidationException.class,
				() -> new HmacSHA256Impl(""));

		assertEquals(
				ErrorCodeEnum.PAYMENT_SIGNATURE_NOT_CONFIGURED.getErrorCode(),
				exception.getErrorCode());
		assertEquals(
				ErrorCodeEnum.PAYMENT_SIGNATURE_NOT_CONFIGURED.getErrorMessage(),
				exception.getErrorMessage());
		assertEquals(
				ErrorCodeEnum.PAYMENT_SIGNATURE_NOT_CONFIGURED.getHttpStatus(),
				exception.getHttpStatus());
	}

	@Test
	void verifiesMatchingSignature() {
		String data = "{\"paymentId\":\"test-123\"}";
		HmacSHA256 hmacSHA256Util = new HmacSHA256Impl("test-secret");
		String signature = hmacSHA256Util.generateHmacSignature(data);

		hmacSHA256Util.verifySignature(data, signature);
	}

	@Test
	void rejectsMismatchedOrMissingSignature() {
		HmacSHA256 hmacSHA256Util = new HmacSHA256Impl("test-secret");
		String requestData = "{\"paymentId\":\"test-123\"}";
		ValidationException mismatchedSignature = assertThrows(
				ValidationException.class,
				() -> hmacSHA256Util.verifySignature(requestData, "bad-signature"));
		assertEquals(ErrorCodeEnum.INVALID_HMAC_SIGNATURE.getErrorCode(), mismatchedSignature.getErrorCode());
		assertEquals(ErrorCodeEnum.INVALID_HMAC_SIGNATURE.getErrorMessage(), mismatchedSignature.getErrorMessage());
		assertEquals(ErrorCodeEnum.INVALID_HMAC_SIGNATURE.getHttpStatus(), mismatchedSignature.getHttpStatus());

		ValidationException missingSignature = assertThrows(
				ValidationException.class,
				() -> hmacSHA256Util.verifySignature(requestData, null));
		assertEquals(ErrorCodeEnum.INVALID_HMAC_SIGNATURE.getErrorCode(), missingSignature.getErrorCode());
		assertEquals(ErrorCodeEnum.INVALID_HMAC_SIGNATURE.getErrorMessage(), missingSignature.getErrorMessage());
		assertEquals(ErrorCodeEnum.INVALID_HMAC_SIGNATURE.getHttpStatus(), missingSignature.getHttpStatus());
	}
}
