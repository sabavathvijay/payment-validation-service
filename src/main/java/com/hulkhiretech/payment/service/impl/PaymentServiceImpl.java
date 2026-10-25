package com.hulkhiretech.payment.service.impl;

import org.springframework.stereotype.Service;

import com.hulkhiretech.payment.service.interfaces.HmacSHA256Service;
import com.hulkhiretech.payment.service.interfaces.PaymentService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class PaymentServiceImpl implements PaymentService {

    private final HmacSHA256Service hmacSHA256Service;
   

    public PaymentServiceImpl(HmacSHA256Service hmacSHA256Service) {
        this.hmacSHA256Service = hmacSHA256Service;
       
    }

    @Override
    public String createPayment(String paymentRequest, String incomingSign) {
        log.info("====>>>Processing create payment request");

        try {
           
            log.info("=====>paymentReq ====> : {}",paymentRequest);

            hmacSHA256Service.verify(incomingSign, paymentRequest);

            return "Signature Matched \nThe Payment Done Successfully";
            
        } catch (Exception exception) {
            throw new IllegalStateException("Failed to serialize payment request for signature verification", exception);
        }

    }
}
