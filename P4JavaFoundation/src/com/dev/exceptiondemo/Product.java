package com.dev.exceptiondemo;

class OutOfStockException extends Exception {
	public OutOfStockException(String exceptionMessage) {
		super(exceptionMessage);
	}
}

public class Product {

	protected int pid; 
	protected String pName; 
	protected int unitPrice; 
	protected int quantity; 
	protected int stock;
	private int total;
	
	public int getTotal() {
		return total;
	}

	public Product(int pid, String pName, int unitPrice, int quantity, int stock) {
		this.pid = pid;
		this.pName = pName;
		this.unitPrice = unitPrice;
		this.quantity = quantity;
		this.stock = stock;
		try {
		if(this.quantity > this.stock)
			throw new OutOfStockException(pName +" Out of Stock, Available " +this.stock + ", Requested "+this.quantity);
		else
			total = calculateTotal();
			System.out.println("Total for "+ pName+ " is: "+total);
		}
		
		catch(OutOfStockException o) {
			System.err.println(o.getMessage());
		}
		
	}
	
	public int calculateTotal() {
		return unitPrice * quantity;
	}
	public static void main(String[] args) {
		
		Product p = new Product(123, "pen", 100, 10, 5);
		
	}

}