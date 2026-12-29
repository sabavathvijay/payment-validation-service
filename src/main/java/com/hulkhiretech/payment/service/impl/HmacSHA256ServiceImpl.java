package com.hulkhiretech.payment.service.impl;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Objects;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.hulkhiretech.payment.service.interfaces.HmacSHA256Service;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service

public class HmacSHA256ServiceImpl implements HmacSHA256Service {

    @Value("${secreteKey}")
    private String secretKey;

    @Override
    public String generateHmacSHA256(String paymentRequest) {
        Objects.requireNonNull(paymentRequest, "paymentRequest must not be null");

        try {
            Mac mac = Mac.getInstance("HmacSHA256");

            SecretKeySpec keySpec = new SecretKeySpec(
                    secretKey.getBytes(StandardCharsets.UTF_8),
                    "HmacSHA256");

            mac.init(keySpec);

            byte[] hash = mac.doFinal(
                    paymentRequest.getBytes(StandardCharsets.UTF_8));
            log.info("===> HMAC-SHA256 Hash:==> GENERATED : {}", Base64.getEncoder().encodeToString(hash));
            return Base64.getEncoder().encodeToString(hash);

        } catch (Exception exception) {
            
            throw new IllegalStateException("Failed to generate HMAC-SHA256", exception);

        }
    }

    @Override
    public void verify(String incomingSign, String paymentReq) {

        String generatedSign = generateHmacSHA256(paymentReq);
        boolean valid = generatedSign.equals(incomingSign);

        if (!valid) {
        
            throw new IllegalStateException("Failed to generate HMAC-SHA256");

            
            // throw new ValidationException(
            //         "10002",
            //         "Signature verification failed",
            //         org.springframework.http.HttpStatus.BAD_REQUEST);
        
        }
    }

}
