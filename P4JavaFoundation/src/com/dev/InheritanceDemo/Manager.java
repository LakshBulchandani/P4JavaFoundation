package com.dev.InheritanceDemo;

public class Manager extends Employee {

	private int teamSize;
	public Manager(String name, double salary, int teamSize) {
		super(name, salary);
		this.teamSize = teamSize;
	}
	@Override
	public double calculateBonus() {
		if(teamSize >= 3)
			return super.calculateBonus()+500.0;
		else
			return super.calculateBonus();
	}
	
}
