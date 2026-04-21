package com.neobank.backend.controllers;

import com.neobank.backend.models.TransactionRequest;
import com.neobank.backend.services.TransactionService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping("/send")
    public ResponseEntity<?> sendMoney(HttpServletRequest request, @RequestBody TransactionRequest txRequest) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            transactionService.performTransaction(userId, txRequest);
            return ResponseEntity.ok(Map.of("message", "Transaction completed successfully"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/credit")
    public ResponseEntity<?> creditMoney(HttpServletRequest request, @RequestBody TransactionRequest txRequest) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            transactionService.creditTransaction(userId, txRequest);
            return ResponseEntity.ok(Map.of("message", "Money credited successfully"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
