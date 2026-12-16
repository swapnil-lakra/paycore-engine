package com.paycore.domain;

import java.time.Instant;
import java.util.Objects;

public class PaymentRequest {
    private final String requestId;
    private final String accountId;
    private final double amount;
    private final PaymentMode paymentMode;
    private final Instant requestedAt;

    public PaymentRequest(
        String requestId, String accountId, 
        double amount, PaymentMode paymentMode,
        Instant requestedAt
    ){
        if(requestId == null || requestId.isBlank()){
            throw new IllegalArgumentException("Request id must not be null or blank");
        }

        if(accountId == null || accountId.isBlank()){
            throw new IllegalArgumentException("Account id must not be null or blank");
        }

        if(amount <= 0){
            throw new IllegalArgumentException("Payment amount must be greater than zero");
        }

        if(paymentMode == null){
            throw new IllegalArgumentException("Payment mode must not be null");
        }

        this.requestId = requestId;
        this.accountId = accountId;
        this.amount = amount;
        this.paymentMode = paymentMode;
        this.requestedAt = requestedAt != null ? requestedAt : Instant.now();
    }

    public String getRequestedId(){
        return requestId;
    }

    public String getAccountId(){
        return accountId;
    }

    public double getAmount(){
        return amount;
    }

    public PaymentMode getPaymentMode(){
        return paymentMode;
    }

    public Instant getRequestedAt(){
        return requestedAt;
    }

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof PaymentRequest that)) return false;
        return Objects.equals(requestId, that.requestId);
    }

    @Override
    public int hashCode(){
        return Objects.hash(requestId);
    }

    @Override
    public String toString(){
        return "PaymentRequest{" +
                "requestId='" + requestId + '\'' +
                ", accountId='" + accountId + '\'' +
                ", amount=" + amount +
                ", paymentMode=" + paymentMode +
                ", requestedAt=" + requestedAt +
                '}';
    }
}
