package com.bank.service;

import java.util.HashMap;

import com.bank.model.Account;


public class BankService {

    private HashMap<Integer, Account> accounts = new HashMap<>();

    // Create Account
    public void createAccount(int accNo, String name, double balance) {
        Account acc = new Account(accNo, name, balance);
        accounts.put(accNo, acc);
        System.out.println("Account created successfully");
    }

    // Deposit
    public void deposit(int accNo, double amount) {
        Account acc = accounts.get(accNo);
        if (acc != null) {
            acc.setBalance(acc.getBalance() + amount);
            System.out.println("Amount deposited successfully");
        } else {
            System.out.println("Account not found");
        }
    }

    // Withdraw
    public void withdraw(int accNo, double amount) {
        Account acc = accounts.get(accNo);
        if (acc != null) {
            if (acc.getBalance() >= amount) {
                acc.setBalance(acc.getBalance() - amount);
                System.out.println("Amount withdrawn successfully");
            } else {
                System.out.println("Insufficient balance");
            }
        } else {
            System.out.println("Account not found");
        }
    }

    // Check Balance
    public void checkBalance(int accNo) {
        Account acc = accounts.get(accNo);
        if (acc != null) {
            System.out.println("Balance: " + acc.getBalance());
        } else {
            System.out.println("Account not found");
        }
    }
}
