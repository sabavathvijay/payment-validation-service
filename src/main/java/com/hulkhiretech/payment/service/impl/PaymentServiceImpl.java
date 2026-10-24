package com.hulkhiretech.payment.service.impl;

import com.hulkhiretech.payment.pojo.PaymentReq;
import com.hulkhiretech.payment.service.interfaces.PaymentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class PaymentServiceImpl implements PaymentService {

    @Override
    public PaymentReq createPayment(PaymentReq paymentRequest) {
        log.info("Processing create payment request");

        return paymentRequest;
    }
}
