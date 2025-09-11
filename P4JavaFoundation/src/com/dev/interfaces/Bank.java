package com.dev.interfaces;

public interface Bank {
	int minBalance = 1000; //implicitly static and final
	abstract void method();
	public void credit();
	public void debit();
	public void calculateInterest();
	
	//We cannot override static methods
	public static void staticMethod() {
		System.out.println("Static Method inside Interface");
	}
	
	public default void defaultMethod() {
		System.out.println("Default Method inside Interface");
	}
	
}
