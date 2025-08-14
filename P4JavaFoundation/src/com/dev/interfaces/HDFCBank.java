package com.dev.interfaces;

public class HDFCBank implements Bank, RBI{

	@Override
	public void credit() {
		
		System.out.println("HDFC - Credit Method");
		
	}

	@Override
	public void debit() {

		System.out.println("HDFC - Debit Method");
		
	}

	@Override
	public void calculateInterest() {

		System.out.println("HDFC - Calculate Interest 2%");
		
	}
	
	public void fundTxnNEFT() {
		System.out.println("HDFC - Fund Transfer Using NEFT");
	}
	
	public void payUtilityBill() {
		System.out.println("HDFC - Utility Bill");
	}
	
	public void chackMinBalance() {
		System.out.println("The Minimal Balance is: " +minBalance);
	}

	@Override
	public void guidelines() {
		
		System.out.println("HDFC - Overidden Guidelines Method");
		
	}

	@Override
	public void FIGuidelines() {

		System.out.println("HDFC - Overriden from FI");
	}
	
	//int minBalance = 2000;
	
}
