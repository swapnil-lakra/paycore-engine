package com.paycore.gateway;

import com.paycore.domain.PaymentMode;
import com.paycore.domain.PaymentRequest;
import com.paycore.domain.TransactionReceipt;
import com.paycore.domain.TransactionStatus;

public class UpiPaymentProcessor extends AbstractPaymentProcessor {
    
    @Override
    public PaymentMode supportedMode(){
        return PaymentMode.UPI;
    }

    protected TransactionReceipt executeGatewayPayment(PaymentRequest request){
        return buildReceipt(
            request,
            TransactionStatus.SUCCESS,
            "Settled via UPI instant rail");
    }
}
