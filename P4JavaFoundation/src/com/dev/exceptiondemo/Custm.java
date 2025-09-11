package com.dev.exceptiondemo;

public class Custm {
	private int custId;
	private String custName;
	private String custGender;
	private String accountType;
	private String custCity;
	
	public Custm(int custId, String custName, String custGender, String accountType, String custCity) {
		super();
		this.custId = custId;
		this.custName = custName;
		this.custGender = custGender;
		this.accountType = accountType;
		this.custCity = custCity;
	}

	public int getCustId() {
		return custId;
	}

	public void setCustId(int custId) {
		this.custId = custId;
	}

	public String getCustName() {
		return custName;
	}

	public void setCustName(String custName) {
		this.custName = custName;
	}

	public String getCustGender() {
		return custGender;
	}

	public void setCustGender(String custGender) {
		this.custGender = custGender;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public String getCustCity() {
		return custCity;
	}

	public void setCustCity(String custCity) {
		this.custCity = custCity;
	}

	@Override
	public String toString() {
		return "Custm [custId=" + custId + ", custName=" + custName + ", custGender=" + custGender + ", accountType="
				+ accountType + ", custCity=" + custCity + "]";
	}
}
