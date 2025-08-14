package com.dev.abstraction;

public class TestEmployee {

	public static void main(String[] args) {
		
		PartTimeEmployee pte = new PartTimeEmployee("Jamie", "Management", 25);
		pte.calculateSalary();
		pte.downloadPayslip();
		System.out.println();
		
		FullTimeEmployee fte = new FullTimeEmployee("Kim", "Accounts", 35);
		fte.calculateSalary();
		fte.downloadPayslip();
		System.out.println();
	}

}
