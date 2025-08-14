package com.dev.InheritanceDemo;

//parent
//ClassA is a parent to ClassB
class ClassA{
	
	int i = 10;
	ClassA(){
		System.out.println("I am the Default Constructor for ClassA");
	}
	
	public void parentMethod() {
		System.out.println("Class A - Parent Method");
	}
}

//child
//is-a relationship
//ClassB is a child to ClassA
class ClassB extends ClassA{
	
	int j = 20;
	
	public ClassB() {
		super(); //Call the Constructor of the Parent Class
		System.out.println("I am a Default Constructor of ClassB");
	}
	
	public void childMethod() {
		parentMethod();
		System.out.println("Class B - Child Method");
	}
	
	public void addition() {
		System.out.println(i+j);
	}
}


public class SimpleInheritance {

	public static void main(String[] args) {
		//has a relationship with ClassA
		ClassA obj = new ClassA();
		obj.parentMethod();
		
		System.out.println();
		ClassB objB = new ClassB();
		objB.childMethod();
		objB.parentMethod();
		objB.addition();
	}

}
