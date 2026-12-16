package com.paycore.gateway;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

import com.paycore.domain.PaymentConstants;
import com.paycore.domain.PaymentRequest;
import com.paycore.domain.TransactionReceipt;
import com.paycore.domain.TransactionStatus;
import com.paycore.exception.InvalidPaymentException;

public abstract class AbstractPaymentProcessor implements PaymentProcessor {
    
    @Override
    public final TransactionReceipt process(PaymentRequest request){
        Objects.requireNonNull(request, "PaymentRequest must not be null");
        validateRequest(request);
        return executeGatewayPayment(request);
    }

    protected void validateRequest(PaymentRequest request){
        if(request.getPaymentMode() != supportedMode()){
            throw new InvalidPaymentException(
                "Unsupported payment mode "
                + request.getPaymentMode() 
                + " for processor "
                + getClass().getSimpleName()
            );
        }

        if(request.getAmount() < PaymentConstants.MIN_TRANSFER_AMOUNT){
            throw new InvalidPaymentException(
                "Amount must be at least " 
                + PaymentConstants.MIN_TRANSFER_AMOUNT
                + " " + PaymentConstants.DEFAULT_CURRENCY
            );
        }
    }

    protected TransactionReceipt buildReceipt(
        PaymentRequest request,
        TransactionStatus status,
        String message
    ){
        String txnId = "TXN-" + UUID.randomUUID()
            .toString().substring(0, 8).toUpperCase();

        return new TransactionReceipt(
            txnId, 
            request.getRequestedId(), 
            request.getAccountId(), 
            request.getAmount(), 
            request.getPaymentMode(), 
            status,
            message,
            Instant.now());
    }

    protected abstract TransactionReceipt executeGatewayPayment(PaymentRequest request);
}
