package com.dev.stringreferencedatatype;

//class in java, reference data type
//Sequence of char
//Final Class, prevents from Inheritance
//Immutable

public class StringDemo {

	public static void main(String[] args) {
		
		String str = "Welcome"; //String literal, String constant pool
		
		//New String object created in memory
		String str1 = new String();
		str1 = "Hello";
		
		String str2 = new String("Welcome to Deloitte");
		
		char charAt = str.charAt(3);
		System.out.println(charAt);
		
		int compareTo = str.compareTo(str2);
		System.out.println(compareTo);
		
		String concat = str.concat(str1);
		System.out.println(concat);
		
		str = str.concat(str1); //assign or reassign as String is immutable
		System.out.println(str);
		
		String substring = str2.substring(10);
		System.out.println(substring);
		
		System.out.println(str2.substring(5,11));
		
		String str4 = "               Deloitte              ";
		System.out.println(str4);
		System.out.println(str4.strip());
		System.out.println(str4.stripLeading());
		System.out.println(str4.stripTrailing());
		
		System.out.println(str.toUpperCase());
		System.out.println(str.toLowerCase());
		
		String s = "Deloitte";
		String s1 = new String("deloitte");
		
		System.out.println(s == s1);
		System.out.println(s.equals(s1));
		System.out.println(s.equalsIgnoreCase(s1));
		
		System.out.println(s1.startsWith("d"));
		System.out.println(s1.startsWith("e"));
		
		System.out.println(s1.endsWith("d"));
		System.out.println(s1.endsWith("e"));
		
		System.out.println(s.replace('t', 'T'));
		
		System.out.println(str1.length());
		
		String str22 = "Hello";
		System.out.println(str22.substring(3));
		
		
	}

}
