package com.dev.exceptiondemo;

public class MyException extends Exception{
	
	public MyException(int age) {
		System.err.println("Not Eligible for "+age+" years");
	}
}
