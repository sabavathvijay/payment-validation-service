package com.hulkhiretech.payment.security;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Collections;

import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hulkhiretech.payment.service.interfaces.HmacSHA256Service;
import com.hulkhiretech.payment.util.JsonUtil;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class HmacFilter extends OncePerRequestFilter {

    public final HmacSHA256Service hmacSHA256Service;


    private final JsonUtil jsonUtil;

    public HmacFilter(HmacSHA256Service hmacSHA256Service, JsonUtil jsonUtil) {
        this.hmacSHA256Service = hmacSHA256Service;
        this.jsonUtil = jsonUtil;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {


        WrappedRequest wrappedRequest = new WrappedRequest(request);

        String incomingSign = wrappedRequest.getHeader("incomingSign");

        // // requestBody as Json String

        StringBuilder requestBody = new StringBuilder();
        BufferedReader reader = wrappedRequest.getReader();
        String line;
        while ((line = reader.readLine()) != null) {
        requestBody.append(line);
        }
        reader.close();

        String requestJson = jsonUtil.prepareFormattedJson(requestBody.toString());

        hmacSHA256Service.verify(incomingSign, requestJson);

        setHmacAuthentication(incomingSign,wrappedRequest);

        // ==> Continue the filter chain

        filterChain.doFilter(wrappedRequest, response);

    }

    // setAuthentication method to set the authentication in the SecurityContext
    public void setHmacAuthentication(String incomingSign,HttpServletRequest request) {

    SecurityContext securityContext = SecurityContextHolder.createEmptyContext();

   HmacAuthenticationToken authentication = new HmacAuthenticationToken("Merchant", null,
    Collections.emptyList());
    authentication.setDetails(incomingSign);

    securityContext.setAuthentication(authentication);

    SecurityContextHolder.setContext(securityContext);


    }

  

}
