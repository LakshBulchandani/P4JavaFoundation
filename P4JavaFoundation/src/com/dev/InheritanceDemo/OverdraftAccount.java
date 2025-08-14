package com.dev.InheritanceDemo;

public class OverdraftAccount extends Account{
	
	private double overdraftLimit;
	
	public OverdraftAccount(String accountNumber, double balance, double overdraftLimit) {
		super(accountNumber, balance);
		this.overdraftLimit = overdraftLimit;
	}
	
	public double getOverdraftLimit() {
		return overdraftLimit;
	}

	@Override
	public void withdraw(double amount) {
		if(amount > 0 && amount <= getBalance() + overdraftLimit) {
			super.withdraw(amount);
		}
	}
	
	
	
}
