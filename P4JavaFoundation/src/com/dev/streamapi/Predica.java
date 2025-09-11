package com.dev.streamapi;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class MapTrx {
	private Map<String, List<Double>> trMap;
	
	public MapTrx( ) {
		trMap = new HashMap<>();
	}
	public void addTransaction(String type, double amount) {
		trMap.putIfAbsent(type, new ArrayList<>());
        trMap.get(type).add(amount);
	}
	public Map<String, List<Double>> getTrMap() {
		return trMap;
	}
}

public class Predica {

	public static void main(String[] args) {
		MapTrx m = new MapTrx();
		m.addTransaction("credit", 5000);
		m.addTransaction("debit", 3000);
		m.addTransaction("credit", 4000);
		m.addTransaction("debit", 6000);
		m.addTransaction("credit", 8000);
		m.addTransaction("debit", 7000);
		m.addTransaction("credit", 2345);
		m.addTransaction("debit", 3253);
		Predicate<? super Entry<String, List<Double>>> trCredit = trx -> trx.getKey().equals("credit");
		Predicate<? super Entry<String, List<Double>>> trDebit = trx -> trx.getKey().equals("debit");
		//Predicate<MapTrx> trDebit = trx -> trx.getTrMap().containsKey("debit");
		Map<String, List<Double>> credit = m.getTrMap().entrySet().stream().filter(trCredit)
				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
		System.out.println("Credit Transactions:");;
		
		credit.forEach((k,v) -> {
			System.out.println(k + ", " + v);
		});
		System.out.println("Debit Transactions:");
		Map<String, List<Double>> debit = m.getTrMap().entrySet().stream().filter(trDebit)
				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
		
		debit.forEach((k,v) -> {
			System.out.println(k + ", " + v);
		});
	}
}
