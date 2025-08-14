package com.dev.InheritanceDemo;

public class Account {

	private String accountNumber;
	private double balance;
	
	public Account(String accountNumber, double balance) {
		super();
		this.accountNumber = accountNumber;
		this.balance = balance;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public double getBalance() {
		return balance;
	}
	
	public void deposit(double amount) {
		if(amount > 0) {
			balance += amount;
		}
		else
			System.out.println("Enter a positive amount");
	}
	
	public void withdraw(double amount) {
		if(amount > 0 && balance >= amount) {
			balance -= amount;
		}
		else
			System.out.println("Invalid amount or Insufficient Balance");
	}
	
}
