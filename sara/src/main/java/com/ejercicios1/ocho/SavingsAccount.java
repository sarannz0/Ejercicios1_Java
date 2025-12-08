package com.ejercicios1.ocho;

public class SavingsAccount extends Account {
    private double interestRate; 

    public SavingsAccount(double balance, double interestRate) {
        super(balance);
        this.interestRate = interestRate;
    }

    public void addInterest() {
        double interest = balance * interestRate;
        balance += interest;
        System.out.println("Interés añadido: " + interest + ". Nuevo saldo: " + balance);
    }
}
