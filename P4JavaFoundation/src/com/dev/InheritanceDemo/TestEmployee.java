package com.dev.InheritanceDemo;

public class TestEmployee {

	public static void main(String[] args) {
		
		Employee e = new Employee("Jame", 32200);
		e.displayInfo();
		System.out.println("Bonus is: " + e.calculateBonus());
		System.out.println();
		
		Manager m = new Manager("Kim", 32000, 4);
		m.displayInfo();
		System.out.println("Bonus is: " + m.calculateBonus());
		System.out.println();
		
		Developer d = new Developer("Kim", 40000, "Java");
		d.displayInfo();
		System.out.println("Bonus is: " + d.calculateBonus());

	}

}
