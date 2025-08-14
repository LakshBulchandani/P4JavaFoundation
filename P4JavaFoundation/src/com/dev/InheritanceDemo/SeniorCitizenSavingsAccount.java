package com.dev.InheritanceDemo;

public class SeniorCitizenSavingsAccount extends SavingsAccount {

	private double additionalInterest;
	
	
	public SeniorCitizenSavingsAccount(String accountNumber, double balance, double interestRate, double additionalInterest) {
		super(accountNumber, balance, interestRate);
		this.additionalInterest = additionalInterest;
	}
	
	public void scInterest() {
		double interest = getBalance() * additionalInterest/100.0;
		deposit(interest);
	}
	
	
}
