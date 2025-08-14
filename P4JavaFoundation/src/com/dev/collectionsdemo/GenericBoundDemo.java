package com.dev.collectionsdemo;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;

public class GenericBoundDemo {
	
	public static void sample(Collection<? super Integer> collection) {
		//parse all Integers and Number as Number is a superclass to Integer
	}
	public static void sample1(Collection<? extends Number> collection) {
		//Type should be the extended class to Number
	}
	
	public static void studentMethod(Collection<? extends Student> collection) {
		
	}
	public static void studentMethod1(Collection<? super Student> collection) {
		
	}
	
	public static void main(String[] args) {
		sample(new ArrayList<Integer>());
		
		//sample(new ArrayList<Double>());
		//sample(new ArrayList<String>());
		
		sample(new ArrayList<Number>());
		sample(new ArrayList<Object>());
		
		sample1(new LinkedList<Integer>());
		sample1(new LinkedList<Double>());
		
		//sample1(new LinkedList<String>());
		
		sample1(new LinkedList<Byte>());
		sample1(new LinkedList<Short>());
		
		//sample1(new LinkedList<Boolean>());
		
		//sample1(new LinkedList<Object>());
		
		studentMethod(new LinkedList<Student>());
		studentMethod(new LinkedList<Dept>()); //Dept extends Student
		
		//studentMethod(new LinkedList<String>());
		//studentMethod(new LinkedList<Object>());
		//studentMethod(new LinkedList<Number>());
		
		studentMethod1(new LinkedList<Student>());
		
		//studentMethod1(new LinkedList<Dept>()); //Dept extends Student
		//studentMethod1(new LinkedList<String>());
		
		studentMethod1(new LinkedList<Object>());
		
		//studentMethod1(new LinkedList<Number>());
		
	}
}
