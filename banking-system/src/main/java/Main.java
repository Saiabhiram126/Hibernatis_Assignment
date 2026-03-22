package com.vivek;

import com.vivek.entity.*;
import com.vivek.service.*;

public class Main {

    public static void main(String[] args) {

        BankingService service = new BankingService();

        Customer c = new Customer();
        c.setName("Vivek");

        Account acc = new Account();
        acc.setBalance(1000);

        service.addCustomer(c);
        service.createAccount(acc, c);

        service.deposit(acc, 500);
        service.withdraw(acc, 300);

        service.checkBalance(acc);

        System.out.println("🏦 Banking system running!");
    }
}