package com.dev.interfaces;

public abstract class Vehicle {
	protected String brand;
	protected int date;
	protected double cost;
	
	
	
	public Vehicle(String brand, int date, double cost) {
		this.brand = brand;
		this.date = date;
		this.cost = cost;
	}

	public double rent() {
		return cost/12.0;
	}
}
