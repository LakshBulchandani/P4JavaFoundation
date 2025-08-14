package com.dev.interfaces;

public class Bike extends Vehicle implements Insurable{

	public Bike(String brand, int date, double cost) {
		super(brand, date, cost);
		
	}

	@Override
	public void insure() {
		if(rent() > 15000)
			System.out.println("Rent is " +(int)rent()+" And Bike is Insurable");
		else
			System.out.println("Rent is " +(int)rent()+" And Bike is not Insurable");
		
	}

}
