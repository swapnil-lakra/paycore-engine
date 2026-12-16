package com.paycore.gateway;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import com.paycore.domain.PaymentMode;
import com.paycore.exception.InvalidPaymentException;

public class PaymentProcessorRegistry {
    
    private final Map<PaymentMode, PaymentProcessor> processors = new EnumMap<>(PaymentMode.class);
    
    public PaymentProcessorRegistry(List<PaymentProcessor> processorList){
        Objects.requireNonNull(processorList, "Processor list must not be null");
        for(PaymentProcessor processor : processorList){
            PaymentMode mode = Objects.requireNonNull(processor.supportedMode(), "Supported mode must not be null");
            processors.put(mode, processor);
        }
    }

    public PaymentProcessor getProcessor(PaymentMode mode){
        if(mode == null){
            throw new InvalidPaymentException(
                "PaymentMode must not be null");
        }

        PaymentProcessor processor = processors.get(mode);
        if(processor == null){
            throw new InvalidPaymentException(
                "No PaymentProcessor registered for mode: " + mode);
        }
        return processor;
    }
}
