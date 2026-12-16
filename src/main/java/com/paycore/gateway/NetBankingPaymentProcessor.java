package com.paycore.gateway;

import com.paycore.domain.PaymentMode;
import com.paycore.domain.PaymentRequest;
import com.paycore.domain.TransactionReceipt;
import com.paycore.domain.TransactionStatus;

public class NetBankingPaymentProcessor extends AbstractPaymentProcessor {
    
    @Override
    public PaymentMode supportedMode(){
        return PaymentMode.NET_BANKING;
    }

    @Override
    protected TransactionReceipt executeGatewayPayment(PaymentRequest request){
        return buildReceipt(
            request,
            TransactionStatus.SUCCESS,
            "Completed via NetBanking session");
    }
}
