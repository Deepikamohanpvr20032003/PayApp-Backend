package org.example.payapp.repository;

import org.example.payapp.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByFromMobileOrToMobile(String from, String to);

}