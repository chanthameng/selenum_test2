package org.example;

public class BankAccount {
    private String owner;
    private double balance;

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }
        balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public double getBalance() {
        return balance;
    }

    public String getOwner() {
        return owner;
    }

    public static double calculateInterest(double balance, double rate) {
        return balance * rate;
    }


    public void toAccount(BankAccount toAcc, double amount) {
        if (balance<amount){
            System.out.println("not enough money");
        }else {
            toAcc.deposit(amount);
            withdraw(amount);
        }
    }


}
