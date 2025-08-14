package com.dev.polymorphism;

public class ThisMethod {
	
	int val1;
	int val2;
	
	public ThisMethod(int v1) {
		this.val1 = v1;
		System.out.println("single argument constructorfor val1, "+this.val1);
	}
	
	public ThisMethod(int v1, int v2) {
		this(v1);
		this.val2 = v2;
		System.out.println("two arg constructor for val & val2 using constructor chaining " + (this.val1+this.val2));
	}
	
	void display() {
		System.out.println("Welcome to Deloitte");
	}
	
	void invoke() {
		this.display();
	}
	
	static void method1() {
		System.out.println("I am a Static Method");
	}
	

	public static void main(String[] args) {
		ThisMethod obj = new ThisMethod(10);
		ThisMethod ob2 = new ThisMethod(10,20);
		//obj.invoke();
	}

}
