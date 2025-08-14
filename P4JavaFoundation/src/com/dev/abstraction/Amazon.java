package com.dev.abstraction;

public abstract class Amazon {
	private double amazonDiscount;
	
	public Amazon() {
		amazonDiscount = 0.02;
	}
	
	public double getAmazonDiscount() {
		return amazonDiscount;
	}
	
	abstract void sellProduct(double price);

}

/**
 * @author piyus
 *
 */
class AmazonSeller extends Amazon{
	
	private double sellerDiscount;
	
	public AmazonSeller(double sellerDiscount) {
		this.sellerDiscount = sellerDiscount;
	}
	
	@Override
	void sellProduct(double price) {
		double amount = price - (price * (getAmazonDiscount() + sellerDiscount));
		System.out.println("Amount to be paid after discount: " +amount);
	}
}