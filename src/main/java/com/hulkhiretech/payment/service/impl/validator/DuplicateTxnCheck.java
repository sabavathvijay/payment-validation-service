package com.hulkhiretech.payment.service.impl.validator;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.hulkhiretech.payment.entity.MerchantPaymentRequestEntity;
import com.hulkhiretech.payment.exception.ErrorResponseEnum;
import com.hulkhiretech.payment.exception.ValidationException;
import com.hulkhiretech.payment.pojo.PaymentReq;
import com.hulkhiretech.payment.repository.BusinessValidatorRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j 
@Service 
@RequiredArgsConstructor 
public class DuplicateTxnCheck implements BusinessRuleValidator {

  final BusinessValidatorRepository repository;

    @Override
    public void validate(PaymentReq paymentRequest) {
 
      
        log.info("==> DuplicateTxnCheck: {}", paymentRequest);

        
        MerchantPaymentRequestEntity entity = new MerchantPaymentRequestEntity();

        entity.setEndUserId(paymentRequest.getUser().getEndUserId());
        entity.setMerchantTxnReference(paymentRequest.getPayment().getMerchantTxnRef());
        entity.setTransactionRequest(paymentRequest.toString());

        try {
            repository.save(entity);
        } catch (DataIntegrityViolationException ex) {
            throw new ValidationException(
                    ErrorResponseEnum.DUPLICATE_TRANSACTION.getErrorCode(),
                    ErrorResponseEnum.DUPLICATE_TRANSACTION.getErrorMessage(),
                    HttpStatus.CONFLICT);
        }

    }   




}
