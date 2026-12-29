package com.hulkhiretech.payment.security;

import java.io.IOException;

import org.springframework.web.filter.OncePerRequestFilter;

import com.hulkhiretech.payment.exception.ErrorResponseEnum;
import com.hulkhiretech.payment.exception.ValidationException;
import com.hulkhiretech.payment.util.JsonUtil;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ExceptionHandlerFilter extends OncePerRequestFilter {

    public final JsonUtil jsonUtil;

    public ExceptionHandlerFilter(JsonUtil jsonUtil) {
        this.jsonUtil = jsonUtil;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        try {

            filterChain.doFilter(request, response);

        } catch (ValidationException ex) {
            jsonUtil.writeErrorResponse(response, ex.getErrorCode(), ex.getErrorMessage());

        } catch (Exception ex) {
            jsonUtil.writeErrorResponse(response, ErrorResponseEnum.GENERIC_ERROR.getErrorCode(),
                    ErrorResponseEnum.GENERIC_ERROR.getErrorMessage());
                    
        }
    }

}
