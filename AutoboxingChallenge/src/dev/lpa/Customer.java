package dev.lpa;

import java.util.ArrayList;

public class Customer {
    private String name;
    private ArrayList<Double> transactions;
    private double balance = 0;
    public Customer(String name) {
        this.name = name;
        this.transactions = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public String addTransaction(double amount) {
        if(balance+amount>=0){
            transactions.add(amount);
            balance += amount;
            return "Transaction Added";
        } else return "Transaction Failed !!! INSUFFICIENT BALANCE !!!";
        }
    }
