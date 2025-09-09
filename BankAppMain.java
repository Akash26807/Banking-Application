package javaassign;

import java.util.Scanner;

public class BankAppMain {
    public static void main(String[] args) {
        BankService bank = new BankService();
        Scanner sc = new Scanner(System.in);

        // Sample accounts
        bank.createSavingsAccount("SA1001", "Alice", 1000);
        bank.createCurrentAccount("CA2001", "Bob", 2000);

        int choice;
        do {
            System.out.println("\n--- Bank Menu ---");
            System.out.println("1. List Accounts");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Mini Statement");
            System.out.println("6. Daily Report");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            String accNo, toAccNo, remark;
            double amount;

            switch (choice) {
                case 1:
                    bank.listAccounts();
                    break;
                case 2:
                    System.out.print("Enter account no: ");
                    accNo = sc.next();
                    System.out.print("Enter amount: ");
                    amount = sc.nextDouble();
                    bank.deposit(accNo, amount);
                    break;
                case 3:
                    System.out.print("Enter account no: ");
                    accNo = sc.next();
                    System.out.print("Enter amount: ");
                    amount = sc.nextDouble();
                    bank.withdraw(accNo, amount);
                    break;
                case 4:
                    System.out.print("From account no: ");
                    accNo = sc.next();
                    System.out.print("To account no: ");
                    toAccNo = sc.next();
                    System.out.print("Enter amount: ");
                    amount = sc.nextDouble();
                    System.out.print("Enter remark: ");
                    sc.nextLine(); // consume leftover newline
                    remark = sc.nextLine();
                    bank.transfer(accNo, toAccNo, amount, remark);
                    break;
                case 5:
                    System.out.print("Enter account no: ");
                    accNo = sc.next();
                    bank.printMiniStatement(accNo);
                    break;
                case 6:
                    bank.printTransactionReport();
                    break;
                case 0:
                    System.out.println("Thank you for using our banking system!");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        } while (choice != 0);

        sc.close();
    }
}

