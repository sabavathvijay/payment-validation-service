package com.hulkhiretech.payment.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hulkhiretech.payment.entity.MerchantPaymentRequestEntity;

public interface BusinessValidatorRepository extends JpaRepository<MerchantPaymentRequestEntity, Long> {

    // BusinessValidator findByKeyName(String keyName);

}
