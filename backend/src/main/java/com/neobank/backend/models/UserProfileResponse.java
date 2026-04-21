package com.neobank.backend.models;

import java.math.BigDecimal;
import java.util.List;

public class UserProfileResponse {
    private String name;
    private String email;
    private String accountNumber;
    private BigDecimal balance;
    private List<Transaction> recentTransactions;

    public UserProfileResponse() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }

    public List<Transaction> getRecentTransactions() { return recentTransactions; }
    public void setRecentTransactions(List<Transaction> recentTransactions) { this.recentTransactions = recentTransactions; }
}
