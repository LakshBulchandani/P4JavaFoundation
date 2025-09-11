package com.dev.exceptiondemo;

public class B {
	public void show(int age) throws MyException{
		if(age >= 60)
			throw new MyException(age);
		else
			System.out.println("Eligible for "+age+" years");
	}
	public static void main(String[] args) {
		int p = 35;
		B b = new B();
		try {
			b.show(p);
		}
		catch(MyException m) {
			m.printStackTrace();
		}
		finally {
			System.out.println("finally");
		}
	}

}
