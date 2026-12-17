package com.paycore;

import java.time.Instant;
import java.util.List;

import com.paycore.domain.PaymentMode;
import com.paycore.domain.PaymentRequest;
import com.paycore.domain.TransactionReceipt;
import com.paycore.domain.WalletAccount;
import com.paycore.gateway.CardPaymentProcessor;
import com.paycore.gateway.NetBankingPaymentProcessor;
import com.paycore.gateway.PaymentProcessor;
import com.paycore.gateway.PaymentProcessorRegistry;
import com.paycore.gateway.UpiPaymentProcessor;
import com.paycore.repository.AccountRepository;
import com.paycore.repository.InMemoryAccountRepository;
import com.paycore.repository.InMemoryTransactionRepository;
import com.paycore.repository.TransactionRepository;
import com.paycore.service.PaymentService;

public class Main {
    public static void main(String[] args) {
        AccountRepository accountRepository = new InMemoryAccountRepository();
        TransactionRepository transactionRepository = new InMemoryTransactionRepository();

        List<PaymentProcessor> processors = List.of(
            new UpiPaymentProcessor(),
            new CardPaymentProcessor(),
            new NetBankingPaymentProcessor()
        );
        PaymentProcessorRegistry registry = new PaymentProcessorRegistry(processors);
        PaymentService paymentService = new PaymentService(accountRepository, transactionRepository, registry);

        WalletAccount wallet = new WalletAccount("ACC-101", "Swapnil", 5000.0);
        accountRepository.save(wallet);

        PaymentRequest upiRequest = new PaymentRequest(
            "REQ-1",
            "ACC-101",
            1200.0,
            PaymentMode.UPI,
            Instant.now());
        TransactionReceipt upiReceipt = paymentService
                .processPayment(upiRequest);
        System.out.println("UPI Receipt: " + upiReceipt);
        
        PaymentRequest cardRequest = new PaymentRequest(
            "REQ-2",
            "ACC-101",
            2300.0,
            PaymentMode.CARD,
            Instant.now());
        TransactionReceipt cardReceipt = paymentService
                .processPayment(cardRequest);
        System.out.println("Card Receipt: " + cardReceipt);

        System.out.println("Remaining Balance: " + wallet.getBalance());
        System.out.println("Total Transactions: " + paymentService.getTransactionsForAccount("ACC-101").size());
    }
}
