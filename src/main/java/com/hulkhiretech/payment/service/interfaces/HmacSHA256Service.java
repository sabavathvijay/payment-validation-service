package com.hulkhiretech.payment.service.interfaces;



public interface HmacSHA256Service {

    String  generateHmacSHA256(String paymentRequest);

    void verify(String incomingSign, String paymentReq);
}
