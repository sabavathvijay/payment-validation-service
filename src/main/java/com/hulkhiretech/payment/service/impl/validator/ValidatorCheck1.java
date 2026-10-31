package com.hulkhiretech.payment.service.impl.validator;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

@Slf4j 
@Service 
public class ValidatorCheck1 implements BusinessRuleValidator {

    @Override
    public void validate(String paymentRequestString) {
 
        if (paymentRequestString == null || paymentRequestString.isEmpty()) {
            throw new IllegalArgumentException("Payment request string cannot be null or empty");
        }

        log.info("ValidatorCheck1: Payment request string is valid: {}", paymentRequestString);


    }   




}
