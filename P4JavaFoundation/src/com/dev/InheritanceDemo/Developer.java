package com.dev.InheritanceDemo;

public class Developer extends Employee {
	
	private String programmingLanguage;

	public Developer(String name, double salary, String programmingLanguage) {
		super(name, salary);
		this.programmingLanguage = programmingLanguage;
	}

	@Override
	public double calculateBonus() {
		if(programmingLanguage.equals("Java"))
			return super.calculateBonus()+ 500.0;
		else if(programmingLanguage.equals("Python"))
			return super.calculateBonus()+ 200.0;
		else
			return super.calculateBonus();
	}
}
