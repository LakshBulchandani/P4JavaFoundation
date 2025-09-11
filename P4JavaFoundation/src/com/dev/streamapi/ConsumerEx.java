package com.dev.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

class Order {
	private String orderId;
	private double amount;
	public Order(String orderId, double amount) {
		super();
		this.orderId = orderId;
		this.amount = amount;
	}
	public void billProcess() {
		System.out.println("Order Processed "+ orderId + " with amount "+amount);
	}
}

public class ConsumerEx {

	public static void main(String[] args) {
		
		List<String> cn = Arrays.asList("Prem", "David", "Hari", "Jaya", "Mala", "Alok");
		Consumer<String> dn = (c) -> {
			System.out.println(c);
		};
		cn.forEach(dn);
		List<Order> orders = Arrays.asList(new Order("01", 1000),
				new Order("02", 2000),
				new Order("03", 3000),
				new Order("04", 4000));
		Consumer<Order> po = Order::billProcess;
		orders.forEach(po);
	}

}
