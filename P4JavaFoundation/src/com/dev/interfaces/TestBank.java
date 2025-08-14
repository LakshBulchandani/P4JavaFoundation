package com.dev.interfaces;

public class TestBank {

	public static void main(String[] args) {

		HDFCBank hdfc1 = new HDFCBank();
		hdfc1.credit();
		hdfc1.debit();
		hdfc1.calculateInterest();
		hdfc1.chackMinBalance();
		hdfc1.fundTxnNEFT();
		hdfc1.guidelines();
		hdfc1.FIGuidelines();
		hdfc1.defaultMethod();
		Bank.staticMethod();
		System.out.println();
		
		ICICIBank icici1 = new ICICIBank();
		icici1.credit();
		icici1.debit();
		icici1.calculateInterest();
		icici1.defaultMethod();
		System.out.println();
		
		Bank hdfc2 = new HDFCBank();
		hdfc2.credit();
		hdfc2.debit();
		hdfc2.calculateInterest();
		System.out.println();
		
		RBI hdfc3 = new HDFCBank();
		hdfc3.guidelines();
		hdfc3.FIGuidelines();
		System.out.println();
		
		FinancialInstitution hdfc4 = new HDFCBank();
		hdfc4.FIGuidelines();
		

	}

}
