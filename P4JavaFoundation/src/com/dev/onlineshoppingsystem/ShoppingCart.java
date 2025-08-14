package com.dev.onlineshoppingsystem;

public class ShoppingCart {
	String items;
	
	public void add(String item) {
		System.out.println("Added " + item + "to the Shopping Cart!");
	}
	
	public void remove(String item) {
		System.out.println("Removed " + item + "to the Shopping Cart!");
	}
}
