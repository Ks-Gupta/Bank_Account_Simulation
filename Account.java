package Bank_Account_Simulation;

import java.util.*;
import java.util.Scanner;

public class Account{
    private String accountholder;
    private String accountnumber;
    private double balance;
    private List<String> transactionHistory = new ArrayList<>();

    public Account(String accountholder, String accountnumber, double initalDeposit){
        this.accountholder = accountholder;
        this.accountnumber = accountnumber;
        this.balance = initalDeposit;
        transactionHistory.add("Account created with initial deposit: rs " + initalDeposit);
    }

    public String getAccountHolder(){
        return accountholder;
    }

    public String getAccountNumber(){
        return accountnumber;
    }

    public double getBalance(){
        return balance;
    }

    public void deposit(double amount){
        if(amount > 0){
            balance += amount;
            transactionHistory.add("Deposited amount: rs" + amount);
            System.out.print("Successfully deposited rs" + amount);
        } else {
            System.out.println("Deposit amount must be positive!");
            transactionHistory.add("Failed deposit attempt: rs" + amount);
        }
        displayTransactionHistory();
    }

    public void displayTransactionHistory(){
        System.out.println("Transaction History for Account " + accountnumber  + ":");
        for(String transaction : transactionHistory){
            System.out.println(transaction);
        }
    }

    public boolean withdraw(double amount){
        if(amount > 0 && amount <= balance){
            balance -= amount;
            transactionHistory.add("Withdraw amount: rs" + amount);
            System.out.println("Successfully withdraw rs" + amount);
            displayTransactionHistory();
            return true;
        }else{
            System.out.println("Insufficient Balance!");
            transactionHistory.add("Failed Withdraw attempts: rs" + amount);
            displayTransactionHistory();
            return false;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Welcome to the Bank Account Simulation!");
        System.out.print("Enter Account Holder Name:");
        String name = sc.nextLine();

        System.out.print("Enter Account Number:");
        String accNumber = sc.nextLine();

        System.out.print("Enter Initial Deposit Amount: rs");
        double initalDeposit = sc.nextDouble();

        Account account = new Account(name, accNumber, initalDeposit);

        int choice;

        do{
            System.out.println("\n Choose an option:");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch(choice){
                case 1:
                    System.out.print("Enter deposit amount: rs ");
                    double depositAmount = sc.nextDouble();
                    account.deposit(depositAmount);
                    break;
                case 2:
                    System.out.print("Enter withdraw amount: rs ");
                    double withdrawAmount = sc.nextDouble();
                    account.withdraw(withdrawAmount);
                    break;
                case 3:
                    System.out.println("Current Balance rs:" + account.getBalance());
                    break;
            }
        }while (choice != 0);
         System.out.println("Thank you for using the Bank Account Simulation!");

        sc.close();

    }

}