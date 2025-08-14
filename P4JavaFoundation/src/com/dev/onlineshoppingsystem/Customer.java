package com.dev.onlineshoppingsystem;

public class Customer {
	String name;
	String address;
	
	public void login() {
		System.out.println(name + "Logged into the Shopping System!");
	}
	
	public void logout() {
		System.out.println(name + "Logged Out of the Shopping System!");
	}
	
	public void selectProduct(String productName) {
		System.out.println(productName + "Selected!");
	}
}
