package com.paycore.domain;

import java.time.Instant;
import java.util.Objects;

public class WalletAccount extends AuditableEntity {
    
    private final String accountId;
    private final String ownerName;
    private double balance;

    public WalletAccount(String id, Instant createdAt, String accountId, String ownerName, double initialBalance){
        super(id, createdAt);

        if(accountId == null || accountId.isBlank()){
            throw new IllegalArgumentException("Account id must not be null or blank");
        }

        if(ownerName == null || ownerName.isBlank()){
            throw new IllegalArgumentException("Owner name must not be null or blank");
        }

        if(initialBalance < 0){
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }

        this.accountId = accountId;
        this.ownerName = ownerName;
        this.balance = initialBalance;
    }

    public WalletAccount(String accountId, String ownerName, double initialBalance){
        this(accountId, Instant.now(), accountId, ownerName, initialBalance);
    }

    public String getAccountId(){
        return accountId;
    }

    public String getOwnerName(){
        return ownerName;
    }

    public double getBalance(){
        return balance;
    }

    public void deposit(double amount){
        if(amount <= 0){
            throw new IllegalArgumentException("Deposit amount must be greater than zero"); 
        }
        this.balance += amount;
    }

    public void withdraw(double amount){
        if(amount <= 0){
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero");
        }

        if(amount > this.balance){
            throw new IllegalStateException("Insufficient balance for withdrawal");
        }

        this.balance -= amount;
    }

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof WalletAccount that)) return false;
        return Objects.equals(accountId, that.accountId);
    }

    @Override
    public int hashCode(){
        return Objects.hash(accountId);
    }

    @Override
    public String toString(){
        return "WalletAccount{" +
                "accountId='" + accountId + '\'' +
                ", ownerName='" + ownerName + '\'' +
                ", balance=" + balance +
                ", createdAt=" + getCreatedAt() +
                '}';
    }
}
