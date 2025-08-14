package com.dev.polymorphism;

public class CustomerAccounts {
	private String custName;
	private int custDeposit;
	
	public CustomerAccounts() {
		
	}
	public CustomerAccounts(String custName) {
		this.custName = custName;
	}
	public CustomerAccounts(String custName, int custDeposit) {
		this(custName);
		this.custDeposit = custDeposit;
	}
	public void viewDetails() {
		System.out.println("Name: " + custName + "\tDeposit: " + custDeposit);
	}
	
	public static void main(String[] args) {
		CustomerAccounts ca = new CustomerAccounts();
		ca.viewDetails();
		
		CustomerAccounts ca1 = new CustomerAccounts("Jamie");
		ca1.viewDetails();
		
		CustomerAccounts ca2 = new CustomerAccounts("Jamie", 50000);
		ca2.viewDetails();
	}
}
