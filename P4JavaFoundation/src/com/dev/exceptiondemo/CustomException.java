package com.dev.exceptiondemo;

class InvalidNameException extends Exception {
	public InvalidNameException(String eName) {
		super(eName);
	}
}
public class CustomException {
	public static void validName(String eName) {
	try {
		if(eName.length() < 3)
			throw new InvalidNameException("You have entered an invalid name");
		else
			System.out.println("Hello "+eName);
	}
	catch(InvalidNameException i) {
		System.out.println(i.getMessage()	);
	}
	
	}
	public static void main(String[] args) {
		validName("Laksh");
	}
	
}
