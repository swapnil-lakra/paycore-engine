package com.paycore.gateway;

import com.paycore.domain.PaymentMode;
import com.paycore.domain.PaymentRequest;
import com.paycore.domain.TransactionReceipt;

public interface  PaymentProcessor {
    
    PaymentMode supportedMode();

    TransactionReceipt process(PaymentRequest request);

    default boolean supportsRefund(){
        return false;
    }
}

