package com.hulkhiretech.payment.service.impl.validator;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;

import com.hulkhiretech.payment.pojo.PaymentReq;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class RulesValidator {

    ApplicationContext applicationContext;

    public RulesValidator(ApplicationContext applicationContext) {
        this.applicationContext = applicationContext;
    }

    @Value("${validator.ruleslist}")
    String validatorRules;

    public void runValidation(PaymentReq paymentRequestString) {


        List<String> rules = List.of(validatorRules.split(","));

        rules.forEach(check -> {

            BusinessRuleValidator bean = applicationContext.getBean(BusinessValidatorEnum.getValidatorByName(check));

            bean.validate(paymentRequestString);

            log.info("======================================");
            log.info("==> validatorRules : {}", validatorRules);

        });

        log.info("==> RulesValidator: {}", paymentRequestString);

    }

}
