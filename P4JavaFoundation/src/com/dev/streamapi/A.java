package com.dev.streamapi;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class A {

	public static void main(String[] args) {
		// find any String that contains letter 'i'
		List<String> sList = Arrays.asList("United States","India","China","Russia","Japan","Brazil","Cuba","SouthAfrica");
		
		sList.stream().sorted((n1, n2) -> n1.length() > n2.length()? 1:n1.length()<n2.length()?-1:0).forEach(System.out::println);
		List<Integer> nList = Arrays.asList(12,69,5,8,41,28,90,1,88);
		int secondLargest = nList.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
		System.out.println(secondLargest);
		
		Map<Character, List<String>> grpBy = sList.stream().collect(Collectors.groupingBy(s -> s.charAt(0)));
		grpBy.forEach((k,v) -> System.out.println(k+ " " +v));
		
		long sum = nList.stream().filter(n -> n%2==0).mapToInt(Integer::intValue).sum();
		System.out.println(sum);
		System.out.println();
		
		sList.stream().filter(n -> n.contains("i")).forEach(System.out::println);
		
		List<String> sList1 = Arrays.asList("United States","India","China","Russia","Japan","Brazil","Cuba","SouthAfrica","China");
		Set<String> set = sList1.stream().collect(Collectors.toSet());
		System.out.println();
		set.forEach(System.out::println);
	}

}
