package org.example.payapp.service;

import org.example.payapp.model.Account;
import org.example.payapp.model.Transaction;
import org.example.payapp.model.User;
import org.example.payapp.repository.AccountRepository;
import org.example.payapp.repository.TransactionRepository;
import org.example.payapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private AccountRepository accountRepo;

    @Autowired
    private TransactionRepository transactionRepo;

    //  ADD THIS (NEW)
    @Autowired
    private UserRepository userRepo;

    //  MONEY TRANSFER (UNCHANGED)
    @Transactional
    public String transfer(String from, String to, double amount) {

        if (from.equals(to)) {
            return "Sender and receiver cannot be same";
        }

        if (amount <= 0) {
            return "Invalid amount";
        }

        Account sender = accountRepo.findByMobile(from)
                .orElseThrow(() -> new RuntimeException("Sender not found"));

        Account receiver = accountRepo.findByMobile(to)
                .orElseThrow(() -> new RuntimeException("Receiver not found"));

        if (sender.getBalance() < amount) {
            return "Insufficient balance";
        }

        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);

        accountRepo.save(sender);
        accountRepo.save(receiver);

        Transaction t = new Transaction();
        t.setFromMobile(from);
        t.setToMobile(to);
        t.setAmount(amount);

        transactionRepo.save(t);

        return "Transfer successful";
    }

    //  ONLY THIS METHOD CHANGED (NOW USING userId)
    public List<Transaction> getTransactions(Long userId) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String mobile = user.getMobile();

        return transactionRepo.findByFromMobileOrToMobile(mobile, mobile);
    }

    // GET BALANCE (UNCHANGED)
    public double getBalance(String mobile) {

        Account account = accountRepo.findByMobile(mobile)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        return account.getBalance();
    }
}