package javaassign;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Account {
    protected String accountNo;
    protected String holderName;
    protected double balance;
    protected LocalDate openedDate;
    protected List<String> transactions = new ArrayList<>();

    public Account(String accountNo, String holderName, double balance) {
        this.accountNo = accountNo;
        this.holderName = holderName;
        this.balance = balance;
        this.openedDate = LocalDate.now();
    }

    public abstract boolean withdraw(double amount);

    public void deposit(double amount) {
        balance += amount;
        transactions.add("Deposited: $" + amount + " on " + LocalDate.now());
    }

    public boolean transfer(Account toAccount, double amount) {
        return transfer(toAccount, amount, "");
    }

    public boolean transfer(Account toAccount, double amount, String remark) {
        if (this.withdraw(amount)) {
            toAccount.deposit(amount);
            transactions.add("Transferred $" + amount + " to " + toAccount.accountNo + " | Remark: " + remark);
            return true;
        }
        return false;
    }

    public void miniStatement() {
        System.out.println("Mini Statement for " + accountNo + " (" + holderName + "):");
        transactions.forEach(System.out::println);
    }

    // Getters & Setters
    public String getAccountNo() {
        return accountNo;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public LocalDate getOpenedDate() {
        return openedDate;
    }

    public List<String> getTransactions() {
        return transactions;
    }
}
