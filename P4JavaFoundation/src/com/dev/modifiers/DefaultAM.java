package com.dev.modifiers;

import com.dev.modifiers.NestedClassDemo.StaticInnerClass;

class Demo{
	
	int var;
	static int var1;
	
	public Demo() {
		System.out.println("I am a Default Constructor");
	}
	
	void method1() {
		System.out.println("I am a Default Non-Static Method" + var + var1);
	}
	
	static void method2() {
		System.out.println("I am a Default Static Method" + var1);
	}
	
}

public class DefaultAM {

	public static void main(String[] args) {
		Demo demoObj = new Demo();
		demoObj.var = 10;
		demoObj.method1();
		Demo.method2();
		
		NestedClassDemo.StaticInnerClass staticNested = new NestedClassDemo.StaticInnerClass();
		staticNested.print();
		
		StaticInnerClass staticNested1 = new StaticInnerClass();
		staticNested1.print();
	}

}
