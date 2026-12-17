package com.paycore;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Instant;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.paycore.domain.PaymentMode;
import com.paycore.domain.PaymentRequest;
import com.paycore.domain.TransactionReceipt;
import com.paycore.domain.TransactionStatus;
import com.paycore.domain.WalletAccount;
import com.paycore.exception.InsufficientBalanceException;
import com.paycore.gateway.CardPaymentProcessor;
import com.paycore.gateway.PaymentProcessorRegistry;
import com.paycore.gateway.UpiPaymentProcessor;
import com.paycore.repository.InMemoryAccountRepository;
import com.paycore.repository.InMemoryTransactionRepository;
import com.paycore.service.PaymentService;

public class PaymentServiceTest {
    private InMemoryAccountRepository accountRepository;
    private InMemoryTransactionRepository transactionRepository;
    private PaymentService paymentService;

    @BeforeEach
    void setUp(){
        accountRepository = new InMemoryAccountRepository();
        transactionRepository = new InMemoryTransactionRepository();
        PaymentProcessorRegistry registry = new PaymentProcessorRegistry(
            List.of(new UpiPaymentProcessor(), new CardPaymentProcessor()));
        paymentService = new PaymentService(accountRepository, transactionRepository, registry);
        accountRepository.save(new WalletAccount("ACC-1", "Swapnil", 2000.0));
    }

    @Test
    void shouldProcessUpiPaymentAndDeductBalance(){
        PaymentRequest request = new PaymentRequest(
            "REQ-10",
            "ACC-1",
            500.0,
            PaymentMode.UPI,
            Instant.now());

        TransactionReceipt receipt = paymentService
            .processPayment(request);

        assertEquals(TransactionStatus.SUCCESS, receipt.getStatus());
        assertEquals(PaymentMode.UPI, receipt.getPaymentMode());
        assertEquals(1500.0, accountRepository
            .findById("ACC-1")
            .orElseThrow()
            .getBalance());
    }

    @Test
    void shouldThrowInsufficientBalanceWhenAmountExceedsBalance(){
        PaymentRequest request = new PaymentRequest("REQ-11", "ACC-1", 5000.0, PaymentMode.CARD, Instant.now());
        assertThrows(InsufficientBalanceException.class, () -> paymentService.processPayment(request));
        assertEquals(2000.0, accountRepository.findById("ACC-1").orElseThrow().getBalance());
    }

    @Test
    void shouldDeduplicateAccountsUsingEqualsAndHashCode(){
        WalletAccount first = new WalletAccount(
            "ACC-1",
            "Swapnil",
            2000.0);
        WalletAccount duplicateId = new WalletAccount(
            "ACC-1",
            "Swapnil",
            9000.0);
        
        Set<WalletAccount> set = new HashSet<>();
        set.add(first);
        set.add(duplicateId);

        assertEquals(1, set.size());
        assertTrue(set.contains(first));
    }
}
