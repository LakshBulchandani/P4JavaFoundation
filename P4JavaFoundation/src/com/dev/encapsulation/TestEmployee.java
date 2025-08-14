package com.dev.encapsulation;

import java.time.LocalDate;

public class TestEmployee {

	public static void main(String[] args) {
		
		Employee1 emp = new Employee1(222,"Stancy","Developer",400000.0,45);
		//emp.setEmpId(111);
		//System.out.println(emp.getEmpId());
		
		//emp.setAge(30);
		//System.out.println(emp.getAge());
		
		//emp.setEmpName("Kim Smith");
		//emp.setSalary(3000000);
		//emp.setDesignation("Jr. Developer");
		//emp.viewDetails();
		
		//System.out.println("Company Name: "+emp.getCompanyName());
		emp.viewDetails();
		
		emp.setSalary(emp.getSalary()*1.1);
		emp.setDoj(LocalDate.of(2025,1,23));
		emp.viewDetails();
	}

}
