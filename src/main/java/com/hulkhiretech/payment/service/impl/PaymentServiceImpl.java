package com.hulkhiretech.payment.service.impl;

import org.springframework.stereotype.Service;

import com.hulkhiretech.payment.service.impl.validator.RulesValidator;
import com.hulkhiretech.payment.service.interfaces.PaymentService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class PaymentServiceImpl implements PaymentService {



   RulesValidator rulesValidator;

   PaymentServiceImpl(RulesValidator rulesValidator) {
        this.rulesValidator = rulesValidator;
    }


    @Override
    public String createPayment(String paymentRequest) {

        try {

            if (paymentRequest == null || paymentRequest.isEmpty()) {
                throw new IllegalArgumentException("Payment request string cannot be null or empty");
            }

            rulesValidator.runValidation(paymentRequest);


            return "Signature Matched \nThe Payment Done Successfully";

        } catch (Exception exception) {
            throw new IllegalStateException("Failed to create payment", exception);
        }
    }

   
    }

