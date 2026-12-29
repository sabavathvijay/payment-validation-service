package com.hulkhiretech.payment.service.impl.validator;

import com.hulkhiretech.payment.pojo.PaymentReq;

public interface BusinessRuleValidator {

    void validate(PaymentReq paymentRequestString);

}
