package com.dev.exceptiondemo;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

class Customer {
	int cid;
	String cName;
	float tCost;
	
	public Customer(int cid, String cName, float tCost) {
		super();
		this.cid = cid;
		this.cName = cName;
		this.tCost = tCost;
	}
}

public class StreamAPIDemo {

	public static void main(String[] args) {
	
		List<Customer> l = new ArrayList<>();
		l.add(new Customer(32, "David", 4093));
		l.add(new Customer(49, "Kim", 1038));
		l.add(new Customer(11, "Jamie", 6723));
		l.add(new Customer(27, "Leela", 3391));
		Stream<Customer> d = l.stream().filter(c -> c.tCost>3000);
		d.forEach((c) -> System.out.println(c.cName + " " + c.tCost));
	}

}
