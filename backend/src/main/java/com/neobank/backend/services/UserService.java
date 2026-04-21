package com.neobank.backend.services;

import com.neobank.backend.models.Account;
import com.neobank.backend.models.Transaction;
import com.neobank.backend.models.User;
import com.neobank.backend.models.UserProfileResponse;
import com.neobank.backend.repositories.AccountDao;
import com.neobank.backend.repositories.TransactionDao;
import com.neobank.backend.repositories.UserDao;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserDao userDao;
    private final AccountDao accountDao;
    private final TransactionDao transactionDao;

    public UserService(UserDao userDao, AccountDao accountDao, TransactionDao transactionDao) {
        this.userDao = userDao;
        this.accountDao = accountDao;
        this.transactionDao = transactionDao;
    }

    public UserProfileResponse getUserProfile(Long userId) {
        User user = userDao.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        Account account = accountDao.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        List<Transaction> transactions = transactionDao.findByAccountId(account.getId());

        UserProfileResponse response = new UserProfileResponse();
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setAccountNumber(account.getAccountNumber());
        response.setBalance(account.getBalance());
        response.setRecentTransactions(transactions);

        return response;
    }
}
