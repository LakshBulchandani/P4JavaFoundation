package com.dev.classandobjects;

public class TestEmployee {

	public static void main(String[] args) {
		
		Employee emp = new Employee();
		emp.empId = 222;
		emp.empName = "Stancy";
		emp.viewEmpDetails();
		System.out.println();
		
		Employee emp1 = new Employee();
		emp1.empId = 333;
		emp1.empName = "Jones";
		emp1.viewEmpDetails();
		System.out.println();
		//System.out.println(DataTypesDemo.str);
		
		Employee emp2 = new Employee(444);
		System.out.println(emp2.empId);
		emp2.viewEmpDetails();
		System.out.println();
		
		Employee emp3 = new Employee("Samarth");
		System.out.println(emp3.empName);
		emp3.viewEmpDetails();
		System.out.println();
		
		Employee emp4 = new Employee(666, "Smith");
		emp4.viewEmpDetails();
		System.out.println();
	}

}
