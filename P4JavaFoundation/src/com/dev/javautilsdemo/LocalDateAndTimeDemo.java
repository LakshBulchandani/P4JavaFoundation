package com.dev.javautilsdemo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LocalDateAndTimeDemo {

	public static void main(String[] args) {
		LocalDateTime now = LocalDateTime.now();
		System.out.println(now);
		
		LocalDateTime of = LocalDateTime.of(2023, 1, 10, 12, 32, 40);
		System.out.println(of);
		
		LocalDateTime plusDays = now.plusDays(5);
		System.out.println(plusDays);
		
		LocalDateTime plusWeeks = now.plusWeeks(2);
		System.out.println(plusWeeks);
		
		LocalDateTime minusDays = now.minusDays(3);
		System.out.println(minusDays);
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
		String format = now.format(formatter);
		System.out.println(format);
		
		boolean isAfter = now.isAfter(of);
		System.out.println(isAfter);
		
		boolean isBefore = now.isBefore(of);
		System.out.println(isBefore);
	}
}
