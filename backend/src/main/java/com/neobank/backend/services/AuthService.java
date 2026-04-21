package com.neobank.backend.services;

import com.neobank.backend.models.Account;
import com.neobank.backend.models.AuthRequest;
import com.neobank.backend.models.AuthResponse;
import com.neobank.backend.models.User;
import com.neobank.backend.repositories.AccountDao;
import com.neobank.backend.repositories.UserDao;
import com.neobank.backend.utils.JwtUtil;
import com.neobank.backend.utils.PasswordUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.Random;

@Service
public class AuthService {

    private final UserDao userDao;
    private final AccountDao accountDao;
    private final JwtUtil jwtUtil;
    private final PasswordUtil passwordUtil;

    public AuthService(UserDao userDao, AccountDao accountDao, JwtUtil jwtUtil, PasswordUtil passwordUtil) {
        this.userDao = userDao;
        this.accountDao = accountDao;
        this.jwtUtil = jwtUtil;
        this.passwordUtil = passwordUtil;
    }

    @Transactional
    public AuthResponse register(AuthRequest request) {
        Optional<User> existingUser = userDao.findByEmail(request.getEmail());
        if (existingUser.isPresent()) {
            throw new RuntimeException("Email already in use");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPasswordHash(passwordUtil.hashPassword(request.getPassword()));
        
        user = userDao.save(user);

        // Create random account number and an initial balance
        Account account = new Account();
        account.setUserId(user.getId());
        account.setAccountNumber(generateRandomAccountNumber());
        account.setBalance(new BigDecimal("15000.00")); // ₹15,000 starting balance
        accountDao.save(account);

        String token = jwtUtil.generateToken(user.getId(), user.getEmail());
        return new AuthResponse(token, new AuthResponse.UserData(user.getName(), user.getEmail()));
    }

    public AuthResponse login(AuthRequest request) {
        User user = userDao.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!passwordUtil.checkPassword(request.getPassword(), user.getPasswordHash())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtUtil.generateToken(user.getId(), user.getEmail());
        return new AuthResponse(token, new AuthResponse.UserData(user.getName(), user.getEmail()));
    }

    private String generateRandomAccountNumber() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }
}
