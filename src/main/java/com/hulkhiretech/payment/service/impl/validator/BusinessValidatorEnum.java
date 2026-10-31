package com.hulkhiretech.payment.service.impl.validator;

import javax.management.RuntimeErrorException;

public enum BusinessValidatorEnum {

    CHECK1("CHECK1",ValidatorCheck1.class),
    CHECK2("CHECK2",ValidatorCheck2.class);


    public final String keyName;
    public final Class<? extends BusinessRuleValidator> map;

     BusinessValidatorEnum(String keyName,Class<? extends BusinessRuleValidator> map){

        this.keyName=keyName;
        this.map= map;

    }


    public  String getKey(){
        return keyName;
    }

    public  Class<? extends BusinessRuleValidator> getMap(){
        return map;
    }

    public static Class<? extends BusinessRuleValidator> getValidatorByName(String key){


        for(BusinessValidatorEnum rule: BusinessValidatorEnum.values()){


            if(rule.getKey().equals(key)){
                return rule.getMap();
            }
        }

       throw new NullPointerException("No Validator Found..!");
    }

}
