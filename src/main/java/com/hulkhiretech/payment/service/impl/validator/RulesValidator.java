package com.hulkhiretech.payment.service.impl.validator;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class RulesValidator {

    ApplicationContext app;

    public RulesValidator(ApplicationContext app) {
        this.app = app;
    }

    @Value("${validator.ruleslist}")
    String validatorRules;

    public void runValidation(String paymentRequestString) {


        // List<String> ruless=List.of(validatorRules.split(","));


        // log.info("==>ruless :  {}",ruless.get(0));

        List<String> rules = List.of(validatorRules.split(","));

        rules.forEach(check -> {

            BusinessRuleValidator bean = app.getBean(BusinessValidatorEnum.getValidatorByName(check));

            bean.validate(paymentRequestString);

            log.info("======================================");
            log.info("==> validatorRules : {}", validatorRules);

        });

        log.info("==> RulesValidator: {}", paymentRequestString);

    }

}
