package com.dev.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Transaction {
	private String type;
	private double amount;
	
	public Transaction(String type, double amount) {
		super();
		this.type = type;
		this.amount = amount;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	@Override
	public String toString() {
		return "Transaction [amount=" + amount + "]";
	}
	
}

public class Predic {
	public static void main(String[] args) {
		List<Transaction> tr = Arrays.asList(new Transaction("credit", 5000),
			new Transaction("debit", 10000), new Transaction("debit", 500),
			new Transaction("credit", 3500));
	
		Predicate<Transaction> ct = trx -> trx.getType().equals("credit");
		Predicate<Transaction> dt = trx -> trx.getType().equals("debit");
		List<Transaction> ct1 = tr.stream().filter(ct).collect(Collectors.toList());
		System.out.println(ct1);
		List<Transaction> dt1 = tr.stream().filter(dt).collect(Collectors.toList());
		System.out.println(dt1);
	}
}
