package com.vivek.service;

import com.vivek.entity.*;
import com.vivek.repository.*;

public class BankingService {

    private CustomerRepository customerRepo = new CustomerRepository();
    private AccountRepository accountRepo = new AccountRepository();
    private TransactionRepository transactionRepo = new TransactionRepository();

    public void addCustomer(Customer c) {
        customerRepo.save(c);
    }

    public void createAccount(Account acc, Customer c) {
        acc.setCustomer(c);
        accountRepo.save(acc);
    }

    public void deposit(Account acc, double amount) {

        acc.setBalance(acc.getBalance() + amount);

        Transaction t = new Transaction();
        t.setType("DEPOSIT");
        t.setAmount(amount);
        t.setAccount(acc);

        transactionRepo.save(t);
    }

    public void withdraw(Account acc, double amount) {

        if (acc.getBalance() >= amount) {
            acc.setBalance(acc.getBalance() - amount);

            Transaction t = new Transaction();
            t.setType("WITHDRAW");
            t.setAmount(amount);
            t.setAccount(acc);

            transactionRepo.save(t);
        } else {
            System.out.println("❌ Insufficient balance");
        }
    }

    public void checkBalance(Account acc) {
        System.out.println("Balance: " + acc.getBalance());
    }
}