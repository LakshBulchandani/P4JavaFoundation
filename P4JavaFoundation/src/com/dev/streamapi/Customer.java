package com.dev.streamapi;

public class Customer {
	private int cId;
	private String cName;
	private int tCost;
	public Customer(int cId, String cName, int tCost) {
		super();
		this.cId = cId;
		this.cName = cName;
		this.tCost = tCost;
	}
	public int getcId() {
		return cId;
	}
	public String getcName() {
		return cName;
	}
	public int gettCost() {
		return tCost;
	}
	@Override
	public String toString() {
		return "Customer [cId=" + cId + ", cName=" + cName + ", tCost=" + tCost + "]";
	}

}
