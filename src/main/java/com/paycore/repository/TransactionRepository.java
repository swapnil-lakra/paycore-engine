package com.paycore.repository;

import java.util.List;

import com.paycore.domain.TransactionReceipt;

public interface  TransactionRepository {
    
    void save(TransactionReceipt receipt);

    List<TransactionReceipt> findByAccountId(String accountId); 
}
