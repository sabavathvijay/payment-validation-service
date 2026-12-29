package com.hulkhiretech.payment.exception;

public enum ErrorResponseEnum {

    VALIDATION_ERROR("10000", "Validation failed for the payment request"),
    PAYMENT_REQUEST_NULL("10001", "Payment request cannot be null"),
    GENERIC_ERROR("10002", "An unexpected error occurred"),
    
    USER_NOT_FOUND("10003", "User not found"),
    DUPLICATE_TRANSACTION("10004", "Duplicate transaction reference");
    


    private final String errorCode;
    private final String errorMessage;

    ErrorResponseEnum(String errorCode, String errorMessage) {
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

}
