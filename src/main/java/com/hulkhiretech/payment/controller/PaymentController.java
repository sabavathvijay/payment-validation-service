package com.hulkhiretech.payment.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hulkhiretech.payment.exception.ErrorResponseEnum;
import com.hulkhiretech.payment.exception.ValidationException;
import com.hulkhiretech.payment.pojo.PaymentReq;
import com.hulkhiretech.payment.service.interfaces.PaymentService;

import lombok.extern.slf4j.Slf4j;

@Slf4j

@RestController
@RequestMapping("/v1/payment")
public class PaymentController {

    private final PaymentService paymentService;
    private final ObjectMapper objectMapper;

    public PaymentController(PaymentService paymentService, ObjectMapper objectMapper) {
        this.paymentService = paymentService;
        this.objectMapper = objectMapper;
    }

    @GetMapping
    public String getPaymentStatus() {
        String response = "Payment validation service is running";
        log.info("Received payment status request: {}", response);
        return response;
    }

    @PostMapping
    public String createPayment(
            @RequestBody PaymentReq paymentRequest) throws JsonProcessingException {

        // if (paymentRequest.getUser().getFirstName().contains("jay")) {

        //     throw new ValidationException(

        //             ErrorResponseEnum.USER_NOT_FOUND.getErrorCode(),
        //             ErrorResponseEnum.USER_NOT_FOUND.getErrorMessage(),
        //             HttpStatus.BAD_REQUEST);
        // }

        String paymentReq = objectMapper.writeValueAsString(paymentRequest);
        String response = paymentService.createPayment(paymentRequest);

        log.info("Received create payment request: {}", response);

        return response;
    }
}
