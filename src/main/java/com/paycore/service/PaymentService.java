package com.paycore.service;

import java.util.List;
import java.util.Objects;

import com.paycore.domain.PaymentRequest;
import com.paycore.domain.TransactionReceipt;
import com.paycore.domain.WalletAccount;
import com.paycore.exception.InsufficientBalanceException;
import com.paycore.exception.InvalidPaymentException;
import com.paycore.gateway.PaymentProcessor;
import com.paycore.gateway.PaymentProcessorRegistry;
import com.paycore.repository.AccountRepository;
import com.paycore.repository.TransactionRepository;

public class PaymentService {
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final PaymentProcessorRegistry processorRegistry;

    public PaymentService(
        AccountRepository accountRepository,
        TransactionRepository transactionRepository,
        PaymentProcessorRegistry processorRegistry
    ){
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
        this.processorRegistry = processorRegistry;
    }

    public TransactionReceipt processPayment(PaymentRequest request){
        Objects.requireNonNull(request, "PaymentRequest must not be null");

        WalletAccount account = accountRepository.findById(request.getAccountId())
          .orElseThrow(() -> new InvalidPaymentException("Account not found: " + request.getAccountId()));

        if(request.getAmount() > account.getBalance()){
            throw new InsufficientBalanceException(
                "Insufficient balance in account " + account.getAccountId()
                            + " for amount " + request.getAmount()
            );
        }

        PaymentProcessor processor = processorRegistry
                    .getProcessor(request.getPaymentMode());
        TransactionReceipt receipt = processor.process(request);

        account.withdraw(request.getAmount());
        accountRepository.save(account);
        transactionRepository.save(receipt);

        return receipt;
    }

    public List<TransactionReceipt> getTransactionsForAccount(String accountId){
        return transactionRepository.findByAccountId(accountId);
    }
}
