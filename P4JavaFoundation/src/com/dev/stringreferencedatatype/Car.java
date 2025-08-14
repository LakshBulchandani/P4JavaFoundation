package com.dev.stringreferencedatatype;

public class Car {
	
	private String company;
	private String model;
	private int engineVersion;
	private String carType;
	
	
	
	public Car(String company) {
		super();
		this.company = company;
	}
	
	
	public Car(String company, String carType) {
		super();
		this.company = company;
		this.carType = carType;
	}

	

	public Car(int engineVersion, String carType) {
		super();
		this.engineVersion = engineVersion;
		this.carType = carType;
	}


	@Override
	public String toString() {
		
		return (company + " " + model + " " + engineVersion + " " + carType);
		
	}
	
	public static void main(String[] args) {
		Car c1 = new Car("BMW");
		System.out.println(c1.toString());
		System.out.println();
		
		Car c2 = new Car("BMW", "Sedan");
		System.out.println(c2.toString());
		System.out.println();
		
		Car c3 = new Car("5", "Hatchback");
		System.out.println(c3.toString());
		System.out.println();
	}
}
