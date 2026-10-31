package com.hulkhiretech.payment.service.impl.validator;

import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Component 
@Slf4j 
public class ValidatorCheck2 implements BusinessRuleValidator {

    @Override
    public void validate(String paymentRequestString) {
        if (paymentRequestString == null || paymentRequestString.isEmpty()) {
            throw new IllegalArgumentException("Payment request string cannot be null or empty");
        }


        log.info("ValidatorCheck2: Payment request string is valid: {}", paymentRequestString);

    }

}
