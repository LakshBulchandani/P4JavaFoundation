package com.dev.onlineshoppingsystem;

public class Product {
	String name;
	int price;
	int quantityAvailable;
	
	public void order() {
		System.out.println("Ordered " + name + "at Price " + price);
	}
	
	public void changePrice(int changedPrice) {
		System.out.println("Changed " + price + "to " + changedPrice);
	}
}
