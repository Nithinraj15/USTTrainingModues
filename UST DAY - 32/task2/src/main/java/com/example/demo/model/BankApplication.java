package com.example.demo.model;
import java.util.Scanner;

public class BankApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter Account ID:");
        String accountId = scanner.nextLine();
        System.out.println("Enter Account Holder Name:");
        String accountHolderName = scanner.nextLine();
        System.out.println("Enter Initial Balance:");
        double initialBalance = scanner.nextDouble();

        BankAccount account = new BankAccount(accountId, accountHolderName, initialBalance);

        account.deposit(500.0);  
        System.out.println("Balance after simple deposit: " + account.getBalance());
        account.withdraw(300.0);
        System.out.println("Balance after simple withdrawal: " + account.getBalance());

        account.deposit(200.0, "depositDescription"); 
        System.out.println("Balance after deposit with description: " + account.getBalance());

        account.withdraw(100.0, "withdrawType"); 
        System.out.println("Balance after withdrawal with type: " + account.getBalance());

        scanner.close();
    }
}
