package com.paycore.repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import com.paycore.domain.TransactionReceipt;

public class InMemoryTransactionRepository implements TransactionRepository{
    
    private final ConcurrentMap<String, List<TransactionReceipt>> receiptsByAccount = new ConcurrentHashMap<>();

    @Override
    public void save(TransactionReceipt receipt){
        Objects.requireNonNull(receipt, "TransactionReceipt must not be null");
        receiptsByAccount
                .computeIfAbsent(receipt.getAccountId(), key -> Collections.synchronizedList(new ArrayList<>()))
                .add(receipt);
    }

    @Override
    public List<TransactionReceipt> findByAccountId(String accountId){
        if(accountId == null || accountId.isBlank()){
            return List.of();
        }

        List<TransactionReceipt> receipts = receiptsByAccount.get(accountId);
        if(receipts == null){
            return List.of();
        }

        synchronized(receipts){
            return List.copyOf(receipts);
        }
    }
}
