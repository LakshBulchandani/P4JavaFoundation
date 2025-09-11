package com.dev.exceptiondemo;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;

class Employee {
	int empId;
	String empName;
	int basic;
	double hra;
	double da;
	double ta;
	double gross;
	public Employee(int empId, String empName, int basic) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.basic = basic;
		hra = 0.12 *basic;
		ta = 0.08 * basic;
		da = 0.1 * basic;
		gross = calculateGross();
	}
	
	public String getEmpName() {
		return empName;
	}

	public double getGross() {
		return gross;
	}

	double calculateGross() {
		return this.basic+this.hra+this.ta+this.da;
	}
}

public class ArrayOfEmp {

	public static void main(String[] args) throws IOException {
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		ArrayList<Employee> arrEmp = new ArrayList<>();
		for(int i = 0; i < 3; i++) {
			System.out.println("Enter Employee Id");
			int id = Integer.parseInt(br.readLine());
			System.out.println("Enter Employee Name");
			String name = br.readLine();
			System.out.println("Enter Employee Salary");
			int basic = Integer.parseInt(br.readLine());
			Employee e = new Employee(id, name, basic);
			arrEmp.add(e);
		}
		
		Iterator<Employee> iterator = arrEmp.iterator();
		while(iterator.hasNext()) {
			Employee next = iterator.next();
			System.out.println("Gross Salary For " +next.getEmpName()+": "+next.getGross());
			double gross = next.getGross();
			if(gross >= 25000)
				System.out.println("Grade A");
			else if(gross >= 10000 && gross < 25000)
				System.out.println("Grade B");
			else
				System.out.println("Grade C");
			System.out.println();
		}
	}

}
