package com.dev.exceptiondemo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamAPIExample {
	public static void main(String[] args) {
		List<String> sList = Arrays.asList("United States","India","China","Russia","Japan","Brazil","Cuba","South Africa");
		List<Integer> nList = Arrays.asList(12,64,3,9,1,3,99,4,6,27);
		List<Custm> custList = new ArrayList<Custm>();
		
		custList.add(new Custm(5, "Belly", "Female", "Basic", "Texas"));
		custList.add(new Custm(1, "Chris", "Male", "Prime", "New York"));
		custList.add(new Custm(4, "Morris", "Male", "Basic", "Washington"));
		custList.add(new Custm(6, "Rose", "Female", "Prime", "Michigan"));
		custList.add(new Custm(10, "Grace", "Female", "Basic", "California"));
		custList.add(new Custm(8, "Tom", "Male", "Basic", "Montana"));
		custList.add(new Custm(11, "Harry", "Male", "Basic", "Washington"));
		custList.add(new Custm(9, "Jenny", "Female", "Basic", "Missouri"));
		custList.stream().sorted(Comparator.comparingInt(Custm::getCustId)).forEach(System.out::println);
		System.out.println();
		custList.stream().filter(c -> c.getAccountType().equals("Basic")).forEach(System.out::println);
		System.out.println();
		List<Custm> cl = custList.stream().filter(c -> c.getCustCity().equals("Washington")).collect(Collectors.toList());
		System.out.println(cl);
		System.out.println();
		Map<String, List<Custm>> cg = custList.stream().collect(Collectors.groupingBy(Custm::getAccountType));
		cg.forEach((accType, custListt) -> {
			System.out.println("Account Type: "+accType);
			custListt.forEach(System.out::println);
		});
		
	}
}
