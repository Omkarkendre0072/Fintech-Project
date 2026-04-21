package com.neobank.backend.services;

import com.neobank.backend.models.Account;
import com.neobank.backend.models.Transaction;
import com.neobank.backend.models.TransactionRequest;
import com.neobank.backend.repositories.AccountDao;
import com.neobank.backend.repositories.TransactionDao;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class TransactionService {

    private final AccountDao accountDao;
    private final TransactionDao transactionDao;

    public TransactionService(AccountDao accountDao, TransactionDao transactionDao) {
        this.accountDao = accountDao;
        this.transactionDao = transactionDao;
    }

    @Transactional
    public void performTransaction(Long userId, TransactionRequest request) {
        if (request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Amount must be greater than zero");
        }

        Account account = accountDao.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if (account.getBalance().compareTo(request.getAmount()) < 0) {
            throw new RuntimeException("Insufficient balance");
        }

        // Deduct from sender
        BigDecimal newBalance = account.getBalance().subtract(request.getAmount());
        accountDao.updateBalance(account.getId(), newBalance);

        // Record transaction
        Transaction transaction = new Transaction();
        transaction.setAccountId(account.getId());
        transaction.setType("DEBIT");
        transaction.setAmount(request.getAmount());
        transaction.setCategory(request.getCategory());
        transaction.setDescription(request.getTargetAccount() + " - " + request.getTitle());
        transactionDao.save(transaction);
    }

    @Transactional
    public void creditTransaction(Long userId, TransactionRequest request) {
        if (request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Amount must be greater than zero");
        }

        Account account = accountDao.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        // Credit to account
        BigDecimal newBalance = account.getBalance().add(request.getAmount());
        accountDao.updateBalance(account.getId(), newBalance);

        // Record CREDIT transaction
        Transaction transaction = new Transaction();
        transaction.setAccountId(account.getId());
        transaction.setType("CREDIT");
        transaction.setAmount(request.getAmount());
        transaction.setCategory(request.getCategory() != null ? request.getCategory() : "Credit");
        transaction.setDescription(request.getTitle() != null ? request.getTitle() : "Money Added");
        transactionDao.save(transaction);
    }
}
