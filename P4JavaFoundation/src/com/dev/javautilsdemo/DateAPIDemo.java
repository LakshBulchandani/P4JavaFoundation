package com.dev.javautilsdemo;

import java.util.Date;

public class DateAPIDemo {

	public static void main(String[] args) {
		
		Date now = new Date();
		System.out.println(now);
		
		Date specificDate = new Date(1735296000000L);
		System.out.println(specificDate);
		
		System.out.println(now.getDay());
		System.out.println(now.getMonth());
		System.out.println(now.getMinutes());
		System.out.println(now.getSeconds());
		System.out.println(now.getTimezoneOffset());
		System.out.println(now.toGMTString());
		System.out.println(now.after(specificDate));
		System.out.println(now.before(specificDate));
		System.out.println(now.compareTo(specificDate));
		
	}

}
