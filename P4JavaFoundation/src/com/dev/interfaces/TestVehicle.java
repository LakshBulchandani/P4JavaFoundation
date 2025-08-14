package com.dev.interfaces;

public class TestVehicle {
	public static void main(String[] args) {
		
		Car c = new Car("BMW", 2022, 400000);
		c.insure();
		
		Bike b = new Bike("KTM", 2021, 200000);
		b.insure();
	}
}