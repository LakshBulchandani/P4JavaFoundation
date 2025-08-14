package com.dev.collectionsdemo;

class GenericClass<T> {
	public void display(T a, T b) {
		System.out.println("The output is: "+a+b);
	}
}

interface GenericInterface<T> {
	T concat(T a, T b);
}

class TestGenericInterfaceInt implements GenericInterface<Integer>{

	@Override
	public Integer concat(Integer a, Integer b) {
		return a+b;
	}
	
}
class TestGenericInterfaceStr implements GenericInterface<String>{

	@Override
	public String concat(String a, String b) {
		return a+b;
	}
	
}

class TestGenericInterfaceEmp implements GenericInterface<Employee>{

	@Override
	public Employee concat(Employee a, Employee b) {
		return null;
	}
	
}

public class GenericsDemo {

	public static void main(String[] args) {
		
		GenericClass<Integer> obj = new GenericClass<>();
		obj.display(10, 20);
		GenericClass<String> obj1 = new GenericClass<>();
		obj1.display("Kim", "Smith");
		
		TestGenericInterfaceInt obj2 = new TestGenericInterfaceInt();
		System.out.println(obj2.concat(10, 20));
		
		TestGenericInterfaceStr obj3 = new TestGenericInterfaceStr();
		System.out.println(obj3.concat("Kim", "Smith"));
		
		Employee emp1 = new Employee(111, "Kim Smith", 45, 4500000.0);
		Employee emp2 = new Employee(222, "Stancy", 24, 6500000.0);
		
		TestGenericInterfaceEmp empObj = new TestGenericInterfaceEmp();
		System.out.println(empObj.concat(emp1, emp2));
	}

}
