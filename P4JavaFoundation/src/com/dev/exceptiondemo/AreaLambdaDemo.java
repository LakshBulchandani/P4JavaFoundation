package com.dev.exceptiondemo;

@FunctionalInterface
interface Circle {
	public double area(double radius);
}

@FunctionalInterface
interface Rectangle {
	public double area(double length, double breadth);
}

public class AreaLambdaDemo {

	public static void main(String[] args) {
		double radius = 5.6;
		double length = 8.9;
		double breadth = 9.7;
		
		Circle c1 = (r) -> {
			return 3.14 *r * r;
		};
		System.out.println("Area of Circle for radius "+radius+" is: "+c1.area(radius));
		
		Rectangle r1 = (l,b) -> {
			return l * b;
		};
		System.out.println("Area of Rectangle for length "+length+" and breadth "+breadth+" is: "+r1.area(length,breadth));
		
	}
}
