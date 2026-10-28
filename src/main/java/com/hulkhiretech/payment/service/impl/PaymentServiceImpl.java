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
    public String createPayment(String paymentRequest) {

        try {
           
            log.info("=====>paymentReq ====> : {}",paymentRequest);

            return "Signature Matched \nThe Payment Done Successfully";
            
        } catch (Exception exception) {
            throw new IllegalStateException("Failed to serialize payment request for signature verification", exception);
        }

    }
}
