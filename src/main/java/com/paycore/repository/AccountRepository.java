package com.paycore.repository;

import java.util.Optional;

import com.paycore.domain.WalletAccount;

public interface  AccountRepository {
    
    Optional<WalletAccount> findById(String accountId);

    void save(WalletAccount account);

    boolean existsById(String accountId);
}
