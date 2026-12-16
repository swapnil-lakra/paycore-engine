package com.paycore.gateway;

import com.paycore.domain.PaymentMode;
import com.paycore.domain.PaymentRequest;
import com.paycore.domain.TransactionReceipt;
import com.paycore.domain.TransactionStatus;

public class CardPaymentProcessor extends AbstractPaymentProcessor {
    
    @Override
    public PaymentMode supportedMode(){
        return PaymentMode.CARD;
    }

    @Override
    public boolean supportsRefund(){
        return true;
    }

    @Override
    protected TransactionReceipt executeGatewayPayment(PaymentRequest request){
        return buildReceipt(request, TransactionStatus.SUCCESS, 
            "Authorized and captured via Card network");
    }

}
