package com.hulkhiretech.payment.service.impl.validator;

import org.springframework.stereotype.Component;

import com.hulkhiretech.payment.pojo.PaymentReq;

import lombok.extern.slf4j.Slf4j;

@Component 
@Slf4j 
public class ValidatorCheck2 implements BusinessRuleValidator {

    @Override
    public void validate(PaymentReq paymentRequestString) {
     


        log.info("ValidatorCheck2: Payment request string is valid: {}", paymentRequestString);

    }

}
