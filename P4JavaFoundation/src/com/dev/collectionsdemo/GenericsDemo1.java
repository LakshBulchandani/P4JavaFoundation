package com.dev.collectionsdemo;

class Container<T> {
	
	T var;
	public void display() {
		System.out.println(var);
	}
	
	public T getVar() {
		return var;
	}
	
	public void setVar(T var) {
		this.var = var;
	}
}

class ContainerNumber<T extends Number> {
	T var;
	public void display() {
		System.out.println(var);
	}
	
	public T getVar() {
		return var;
	}
	
	public void setVar(T var) {
		this.var = var;
	}
}

public class GenericsDemo1 {

	public static void main(String[] args) {

		Container<Integer> obj = new Container<>();
		obj.setVar(100);
		Integer var = obj.getVar();
		System.out.println(var);
		
		Container<String> objStr = new Container<>();
		objStr.setVar("Jame");
		String varStr = objStr.getVar();
		System.out.println(varStr);
		
		Employee emp1 = new Employee(111, "Kim Smith", 45, 4500000.0);
		Container<Employee> objEmp = new Container<>();
		objEmp.setVar(emp1);
		Employee varEmp = objEmp.getVar();
		System.out.println(varEmp.getEmpId() + " " + varEmp.getEmpName());
		objEmp.display();
		
		ContainerNumber<Integer> objInt = new ContainerNumber<>();
		objInt.setVar(1000);
		System.out.println(objInt.getVar());
		objInt.display();
		
		ContainerNumber<Double> objDouble = new ContainerNumber<>();
		objDouble.setVar(1000.0);
		System.out.println(objDouble.getVar());
		objDouble.display();
		
		//ContainerNumber<String> objString = new ContainerNumber<>();
		//ContainerNumber<Employee> objEmp = new ContainerNumber<>();
		
	}

}
