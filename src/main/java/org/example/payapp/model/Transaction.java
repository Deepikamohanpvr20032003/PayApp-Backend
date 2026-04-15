package org.example.payapp.model;

import jakarta.persistence.*;

@Entity
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fromMobile;
    private String toMobile;
    private double amount;

    public Long getId() { return id; }

    public String getFromMobile() { return fromMobile; }
    public void setFromMobile(String fromMobile) { this.fromMobile = fromMobile; }

    public String getToMobile() { return toMobile; }
    public void setToMobile(String toMobile) { this.toMobile = toMobile; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
}