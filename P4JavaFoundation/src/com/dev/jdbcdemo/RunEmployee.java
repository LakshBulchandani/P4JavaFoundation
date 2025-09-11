package com.dev.jdbcdemo;

public class RunEmployee {

	public static void main(String[] args) {
		EmployeeDAO dao = new EmployeeDAO();
		Employee employee = new Employee();
		
		employee.setEid(111);
		employee.setEname("Jaya");
		employee.setSal(1000);
		
		dao.addEmployee(employee);
		
		Employee updateEmployee = new Employee();
		updateEmployee.setEname("Moni");
		updateEmployee.setEid(111);
		dao.updateEmployee(updateEmployee);
		
		dao.getEmployeeById(444);
		dao.deleteEmployee(111);
	}

}
