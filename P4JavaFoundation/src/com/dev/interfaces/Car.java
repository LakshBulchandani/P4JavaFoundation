package com.dev.interfaces;

public class Car extends Vehicle implements Insurable{

	
	public Car(String brand, int date, double cost) {
		super(brand, date, cost);
	}

	@Override
	public void insure() {
		if(rent() > 30000)
			System.out.println("Rent is " +(int)rent()+" And Car is Insurable");
		else
			System.out.println("Rent is " +(int)rent()+" And Car is Not Insurable");
	}
	
}
