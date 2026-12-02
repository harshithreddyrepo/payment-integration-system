package com.hulkhiretech.payment.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hulkhiretech.payment.entity.MerchantPaymentRequest;

public interface MerchantPaymentRequestRepository extends JpaRepository<MerchantPaymentRequest, Long> {
    

}
