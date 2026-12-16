package com.paycore.domain;

import java.time.Instant;
import java.util.Objects;

public class TransactionReceipt {
    
    private final String transactionId;
    private final String requestId;
    private final String accountId;
    private final double amount;
    private final PaymentMode paymentMode;
    private final TransactionStatus status;
    private final String message;
    private final Instant processedAt;

    public TransactionReceipt(
        String transactionId,
        String requestId,
        String accountId,
        double amount,
        PaymentMode paymentMode,
        TransactionStatus status,
        String message,
        Instant processedAt
    ){
        
        if(transactionId == null || transactionId.isBlank()){
            throw new IllegalArgumentException("Transaction id must not be null or blank");
        }

        if(requestId == null || requestId.isBlank()){
            throw new IllegalArgumentException("Request id must not be null or blank");
        }

        if(accountId == null || accountId.isBlank()){
            throw new IllegalArgumentException("Account id must not be null or blank");
        }

        if(amount < 0){
            throw new IllegalArgumentException("Transaction amount cannot be negative");
        }

        if(paymentMode == null){
            throw new IllegalArgumentException("Payment mode must not be null");
        }

        if(status == null){
            throw new IllegalArgumentException("Transaction status must not be null");
        }

        this.transactionId = transactionId;
        this.requestId = requestId;
        this.accountId = accountId;
        this.amount = amount;
        this.paymentMode = paymentMode;
        this.status = status;
        this.message = message;
        this.processedAt = processedAt != null ? processedAt : Instant.now();
    }

    public String getTransactionId(){
        return transactionId;
    }

    public String getRequest(){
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

    public TransactionStatus getStatus(){
        return status;
    }

    public String getMessage(){
        return message;
    }

    public Instant getProcessedAt(){
        return processedAt;
    }
    
    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof TransactionReceipt that)) return false;
        return Objects.equals(transactionId, that.transactionId);
    }

    @Override
    public int hashCode(){
        return Objects.hash(transactionId);
    }

    @Override
    public String toString(){
        return "TransactionReceipt{" +
                "transactionId='" + transactionId + '\'' +
                ", requestId='" + requestId + '\'' +
                ", accountId='" + accountId + '\'' +
                ", amount=" + amount +
                ", paymentMode=" + paymentMode +
                ", status=" + status +
                ", message='" + message + '\'' +
                ", processedAt=" + processedAt +
                '}';
    }
}
