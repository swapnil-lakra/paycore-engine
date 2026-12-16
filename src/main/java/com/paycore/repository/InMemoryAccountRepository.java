package com.paycore.repository;

import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import com.paycore.domain.WalletAccount;

public class InMemoryAccountRepository implements AccountRepository {
    
    private final ConcurrentMap<String, WalletAccount> accounts = 
                            new ConcurrentHashMap<>();
    
    @Override
    public Optional<WalletAccount> findById(String accountId){
        if(accountId == null || accountId.isBlank()){
            return Optional.empty();
        }

        return Optional.ofNullable(accounts.get(accountId));
    }

    @Override
    public void save(WalletAccount account){
        Objects.requireNonNull(account, "WalletAccount must not be null");
        accounts.put(account.getAccountId(), account);
    }

    @Override
    public boolean existsById(String accountId){
        if(accountId == null || accountId.isBlank()){
            return false;
        }
        return accounts.containsKey(accountId);
    }
}
