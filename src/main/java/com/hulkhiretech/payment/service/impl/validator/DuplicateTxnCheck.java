package com.hulkhiretech.payment.service.impl.validator;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hulkhiretech.payment.constant.ErrorCodeEnum;
import com.hulkhiretech.payment.entity.MerchantPaymentRequest;
import com.hulkhiretech.payment.exception.ValidationException;
import com.hulkhiretech.payment.pojo.PaymentReq;
import com.hulkhiretech.payment.repo.MerchantPaymentRequestRepository;
import com.hulkhiretech.payment.service.interfaces.validator.BusinessValidator;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class DuplicateTxnCheck implements BusinessValidator {

	final MerchantPaymentRequestRepository merchantPaymentRequestRepository;
	private final ObjectMapper objectMapper;
	
	public DuplicateTxnCheck(MerchantPaymentRequestRepository merchantPaymentRequestRepository,
			ObjectMapper objectMapper) {
		this.merchantPaymentRequestRepository = merchantPaymentRequestRepository;
		this.objectMapper = objectMapper;
	}

	@Override
	public void validate(PaymentReq paymentReq) {
		log.info("DuplicateTxnCheck.validate called");

		String merchantTxnRef = paymentReq.getPayment().getMerchantTxnRef();
		String endUserId = paymentReq.getUser().getEndUserId();
		String paymentReqJson;
		try {
			paymentReqJson = objectMapper.writeValueAsString(paymentReq);
		} catch (JsonProcessingException e) {
			throw new ValidationException(ErrorCodeEnum.UNEXPECTED_ERROR, e);
		}

		MerchantPaymentRequest merchantPaymentRequest = new MerchantPaymentRequest();
		merchantPaymentRequest.setEndUserId(endUserId);
		merchantPaymentRequest.setMerchantTxnReference(merchantTxnRef);
		merchantPaymentRequest.setTransactionRequest(paymentReqJson);
		
		try {
			MerchantPaymentRequest entity = merchantPaymentRequestRepository.save(merchantPaymentRequest);
			log.info("Entity returned from save: {}", entity);
		} catch (DataIntegrityViolationException e) {
			
			//log.error("DuplicateTxnCheck.validate: Duplicate transaction reference found for merchantTxnRef: {}, endUserId: {}", merchantTxnRef, endUserId);
			log.error("Error while processing request: {}", e.getMessage());
			throw new ValidationException(ErrorCodeEnum.DUPLICATE_TRANSACTION_REFERENCE, e);

		}catch (Exception e) {
			log.error("Error while processing request: {}", e.getMessage());
			throw new ValidationException(ErrorCodeEnum.UNEXPECTED_ERROR, e);
		}
	}
}
