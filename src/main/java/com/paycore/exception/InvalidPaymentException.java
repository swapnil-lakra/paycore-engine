package com.paycore.exception;

public class InvalidPaymentException extends PaymentException {
    
    public InvalidPaymentException(String message){
        super(message);
    }

    public InvalidPaymentException(String message, Throwable cause){
        super(message, cause);
    }
}
