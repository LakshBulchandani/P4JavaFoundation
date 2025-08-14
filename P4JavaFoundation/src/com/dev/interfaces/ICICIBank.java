package com.dev.interfaces;

public class ICICIBank implements Bank {

	@Override
	public void credit() {

		System.out.println("ICICI - Credit Method");
		
	}

	@Override
	public void debit() {

		System.out.println("ICICI - Debit Method");
		
	}

	@Override
	public void calculateInterest() {

		System.out.println("ICICI - Calculate Interest 5%");
		
	}

}
