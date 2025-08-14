package com.dev.abstraction;

abstract class Account{
	
	static final long accNum = 129345;
	String accType = "Savings Account";
	//public abstract int var = 10;
	
	public Account() {
		System.out.println("Constructor for Account Class");
	}
	
	//abstract method
	public abstract void transaction();
	
	//non-static method - preventing it from overriding
	public final void getIFSC() {
		System.out.println("IFSC1002122");
	}
	
}

public class Bank extends Account{
	
	public void getIFSC1() {
		System.out.println("Bank1002122");
	}
	
	public static void main(String[] args) {
		Bank b = new Bank();
		System.out.println(b.accNum);
		System.out.println(b.accType);
		b.getIFSC1();
		b.transaction();
		
		//Abstract Class Cannot be Instantiated
		//Account obj = new Account();
		
		//upcasting
		Account obj = new Bank();
		obj.transaction();
		obj.getIFSC();
	}

	@Override
	public void transaction() {
		System.out.println("Fund Transaction");
		
	}
}
