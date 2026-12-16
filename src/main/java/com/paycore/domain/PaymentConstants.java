package com.paycore.domain;

public final class PaymentConstants {
    public static final double MIN_TRANSFER_AMOUNT = 1.0;
    public static final String DEFAULT_CURRENCY = "INR";

    private PaymentConstants(){
        throw new AssertionError("Utility class cannot be instantiated");
    }
}
