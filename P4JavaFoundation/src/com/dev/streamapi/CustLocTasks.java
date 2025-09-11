package com.dev.streamapi;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CustLocTasks {

	public static void main(String[] args) {
		
		List<Customer> custList = new ArrayList<>();
		custList.add(new Customer(1,"Jamie", 500));
		custList.add(new Customer(2,"Kim", 800));
		custList.add(new Customer(4,"Smith", 200));
		custList.add(new Customer(3,"Jane", 300));
		custList.add(new Customer(9,"Adam", 900));
		custList.add(new Customer(7,"Bob", 100));
		custList.add(new Customer(8,"Chris", 400));
		custList.add(new Customer(10,"Dane", 350));
		custList.add(new Customer(6,"Larry", 695));
		custList.add(new Customer(5,"Perry", 442));
		
		List<Location> locList = new ArrayList<>();
		locList.add(new Location(11,"Russia","Jame"));
		locList.add(new Location(15,"India","Jay"));
		locList.add(new Location(14,"Denmark","Dane"));
		locList.add(new Location(13,"Lithuania","Larry"));
		locList.add(new Location(18,"China","Chris"));
		locList.add(new Location(19,"Peru","Perry"));
		locList.add(new Location(12,"South Africa","Bob"));
		locList.add(new Location(17,"United States","Adam"));
		locList.add(new Location(20,"Brazil","Jane"));
		locList.add(new Location(16,"Cuba","Kim"));
		
		System.out.println(" Sorting Customers By Name");
		custList.stream().sorted((n1, n2) -> n1.getcName().compareTo(n2.getcName())).forEach(System.out::println);
		System.out.println("\n Sorting Locations By Name");
		locList.stream().sorted((n1, n2) -> n1.getlName().compareTo(n2.getlName())).forEach(System.out::println);
		System.out.println("\n Total Cost for Customers: ");
		int totalCost = custList.stream().mapToInt(n1 -> n1.gettCost()).sum();
		System.out.println(totalCost);
		
		Map<String, Object> matchedMap = custList.stream().collect(Collectors.toMap(Customer::getcName,customer -> locList.stream()
				.filter(location -> location.getcName().equals(customer.getcName())).collect(Collectors.toList())));

		matchedMap.forEach((customerName, locationList) -> System.out.println(customerName + " " + locationList));
	   System.out.println();
		
		Map<Object, List<Customer>> grpBycName = custList.stream().collect(Collectors.groupingBy(s -> s.getcName().charAt(0)));
		Map<Object, List<Location>> grpBylName = locList.stream().collect(Collectors.groupingBy(s -> s.getlName().charAt(0)));
		
		System.out.println();
		grpBycName.forEach((k,v) -> System.out.println(k+ " " +v));
		System.out.println();
		grpBylName.forEach((k,v) -> System.out.println(k+ " " +v));
		}
	}

