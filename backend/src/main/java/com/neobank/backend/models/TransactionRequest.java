package com.neobank.backend.models;

import java.math.BigDecimal;

public class TransactionRequest {
    private String targetAccount; // Can be email, UPI, or account number for flexibility
    private BigDecimal amount;
    private String title; // Equivalent to 'description' or 'category' in the frontend
    private String category; // e.g. Recharge, Transfer, Bills

    public TransactionRequest() {}

    public String getTargetAccount() { return targetAccount; }
    public void setTargetAccount(String targetAccount) { this.targetAccount = targetAccount; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
}
