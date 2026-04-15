package org.example.payapp.controller;

import org.example.payapp.model.Transaction;
import org.example.payapp.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    // 4. Transfer Money
    @PostMapping("/transfer")
    public String transfer(@RequestParam String fromMobile,
                           @RequestParam String toMobile,
                           @RequestParam double amount) {

        return transactionService.transfer(fromMobile, toMobile, amount);
    }

    // FIXED: method name corrected
    @GetMapping("/transactions/{userId}")
    public List<Transaction> getTransactions(@PathVariable Long userId) {
        return transactionService.getTransactions(userId);
    }

    //  6. Check Balance
    @GetMapping("/balance/{mobile}")
    public double getBalance(@PathVariable String mobile) {
        return transactionService.getBalance(mobile);
    }
}