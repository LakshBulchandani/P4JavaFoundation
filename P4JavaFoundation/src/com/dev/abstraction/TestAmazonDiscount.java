package com.dev.abstraction;

public class TestAmazonDiscount {

	public static void main(String[] args) {
		
		Amazon a = new AmazonSeller(0.05);
		a.sellProduct(5000);
		
		AmazonSeller as = new AmazonSeller(0.05);
		as.sellProduct(5000);

	}

}
