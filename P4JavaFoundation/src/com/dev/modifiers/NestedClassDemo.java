package com.dev.modifiers;

public class NestedClassDemo {

	String msg = "I am a Nested Class Demo";
	
	public class InnerClass {
		
		public void print() {
			System.out.println("I am Inner Class");
			System.out.println("The Nested Class Message is: "+msg);
		}
		
	}
	
	public static class StaticInnerClass {
		
		public void print() {
			System.out.println("I am a Static Inner Class");
			//System.out.println("The Nested Class Message is: "+msg); // non static variable in static class
		}
		
	}
	
	public static void main(String[] args) {
		
		NestedClassDemo outer = new NestedClassDemo();
		//outer.msg = "Hello";
		System.out.println(outer.msg);
		
		NestedClassDemo.InnerClass obj = outer.new InnerClass();
		obj.print();
		
		NestedClassDemo.StaticInnerClass staticNested = new NestedClassDemo.StaticInnerClass();
		staticNested.print();
		
		StaticInnerClass staticNested1 = new StaticInnerClass();
		staticNested1.print();
	}

}
