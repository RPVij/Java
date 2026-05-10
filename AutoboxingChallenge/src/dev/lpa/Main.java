package dev.lpa;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();

        System.out.println(bank.addCustomer("Preetish"));
        System.out.println(bank.addTransaction("Preetish", 500));
        System.out.println(bank.addTransaction("Preetish", -1000));
        System.out.println(bank.addTransaction("Preetish", 1500));
        System.out.println(bank.addTransaction("Preetish", -1500));
        System.out.println(bank.getCustomerBalance("Preetish"));

        System.out.println(bank.addTransaction("Preyaansh", 500));
    }
}

