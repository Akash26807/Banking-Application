package javaassign;

import java.time.LocalDate;

public class CurrentAccount extends Account {
    private double overdraftLimit;
    private double serviceCharge;

    public CurrentAccount(String accountNo, String holderName, double balance, double overdraftLimit, double serviceCharge) {
        super(accountNo, holderName, balance);
        this.overdraftLimit = overdraftLimit;
        this.serviceCharge = serviceCharge;
    }

    @Override
    public boolean withdraw(double amount) {
        if (balance + overdraftLimit >= amount) {
            balance -= amount;
            balance -= serviceCharge;
            transactions.add("Withdrawn: $" + amount + " + Service Charge: $" + serviceCharge + " on " + LocalDate.now());
            return true;
        } else {
            transactions.add("Withdrawal FAILED due to overdraft limit");
            return false;
        }
    }
}

