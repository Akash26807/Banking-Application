package javaassign;

import java.util.*;

public class BankService {
    private Map<String, Account> accounts = new HashMap<>();

    public void createSavingsAccount(String accountNo, String holderName, double balance) {
        accounts.put(accountNo, new SavingsAccount(accountNo, holderName, balance, 0.04, 500));
    }

    public void createCurrentAccount(String accountNo, String holderName, double balance) {
        accounts.put(accountNo, new CurrentAccount(accountNo, holderName, balance, 1000, 10));
    }

    public void listAccounts() {
        System.out.println("All Accounts:");
        for (Account acc : accounts.values()) {
            System.out.println(acc.getAccountNo() + " | " + acc.getHolderName() + " | Balance: $" + acc.getBalance());
        }
    }

    public boolean deposit(String accNo, double amount) {
        Account acc = accounts.get(accNo);
        if (acc != null) {
            acc.deposit(amount);
            return true;
        }
        return false;
    }

    public boolean withdraw(String accNo, double amount) {
        Account acc = accounts.get(accNo);
        if (acc != null) {
            return acc.withdraw(amount);
        }
        return false;
    }

    public boolean transfer(String fromAccNo, String toAccNo, double amount, String remark) {
        Account from = accounts.get(fromAccNo);
        Account to = accounts.get(toAccNo);
        if (from != null && to != null) {
            return from.transfer(to, amount, remark);
        }
        return false;
    }

    public void printMiniStatement(String accNo) {
        Account acc = accounts.get(accNo);
        if (acc != null) {
            acc.miniStatement();
        }
    }

    public void printTransactionReport() {
        System.out.println("Daily Transaction Report:");
        for (Account acc : accounts.values()) {
            System.out.println("\nAccount: " + acc.getAccountNo());
            acc.getTransactions().forEach(System.out::println);
        }
    }
}
