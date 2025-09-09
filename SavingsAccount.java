package javaassign;

import java.time.LocalDate;

public class SavingsAccount extends Account {
    private double interestRate;
    private double minBalance;

    public SavingsAccount(String accountNo, String holderName, double balance, double interestRate, double minBalance) {
        super(accountNo, holderName, balance);
        this.interestRate = interestRate;
        this.minBalance = minBalance;
    }

    @Override
    public boolean withdraw(double amount) {
        if (balance - amount >= minBalance) {
            balance -= amount;
            transactions.add("Withdrawn: $" + amount + " on " + LocalDate.now());
            return true;
        } else {
            transactions.add("Withdrawal FAILED due to min balance rule");
            return false;
        }
    }
}
