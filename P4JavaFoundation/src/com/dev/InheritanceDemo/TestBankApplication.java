package com.dev.InheritanceDemo;

public class TestBankApplication {

	public static void main(String[] args) {
		
		SavingsAccount sAccount = new SavingsAccount("SA1001", 1000.0, 5.0);
		sAccount.deposit(500.0);
		System.out.println("The Balance in the Account is: " + sAccount.getBalance());
		sAccount.addInterest();
		System.out.println("The Balance After Interest is Added: " + sAccount.getBalance());
		sAccount.withdraw(500.0);
		System.out.println("The Balance After Withdrawal is: " + sAccount.getBalance());
		
		OverdraftAccount odAccount = new OverdraftAccount("OD2003", 20000.0, 10000.0);
		System.out.println("The Overdraft Limit Allowed is: " + odAccount.getOverdraftLimit());
		
		odAccount.withdraw(25000.0);
		System.out.println("The Balance After Withdrawal is: " + odAccount.getBalance());
		
		//Upcasting
		Account odAccount1 = new OverdraftAccount("OD2005", 10000.0, 10000.0);
		odAccount1.withdraw(500.0);
		
		SeniorCitizenSavingsAccount scAccount = new SeniorCitizenSavingsAccount("SC3004", 30000.0, 5.0, 2.0);
		scAccount.scInterest();
		System.out.println(scAccount.getBalance());
		
	}
	
}