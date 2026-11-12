package com.hulkhiretech.payment.service.impl;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.hulkhiretech.payment.exception.ErrorResponseEnum;
import com.hulkhiretech.payment.exception.ValidationException;
import com.hulkhiretech.payment.pojo.PaymentReq;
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
    public String createPayment(PaymentReq paymentRequest) {

       
        
        
        
     
        // if(true){
        //   throw new NullPointerException("Null pointer exception occurred");
        // }


            rulesValidator.runValidation(paymentRequest);


            return "Signature Matched \nThe Payment Done Successfully";

     
    }

   
    }

