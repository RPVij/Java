package dev.lpa;

import java.util.ArrayList;

public class Bank {
    private ArrayList<Customer> customers;

    public Bank(){
        customers = new ArrayList<>();
    }

    public String addCustomer(String name){
        for (Customer c : customers) {
            if (c.getName().equals(name)) {
                return "Customer already exists !!!";
            }
        }
        customers.add(new Customer(name));
        return "Customer added successfully !!!";
    }

    public String addTransaction(String name, double amount){
        for (Customer c : customers) {
            if (c.getName().equals(name)) {
                return c.addTransaction(amount);
            }
        }
        return "Customer does not exist !!!";
    }

    public double getCustomerBalance(String name){
        for (Customer c : customers) {
            if (c.getName().equals(name)) {
                return c.getBalance();
            }
        }
        return -1;
    }
}
