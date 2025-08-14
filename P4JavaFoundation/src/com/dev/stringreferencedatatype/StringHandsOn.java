package com.dev.stringreferencedatatype;

public class StringHandsOn {

	public static void main(String[] args) {
		
		int upper = 0, lower = 0, digit = 0, special = 0, space = 0;
		String str = "Welcome to Deloitte 2025 !!!";
		
		if(str == str.toUpperCase())
			System.out.println("Uppercase");
		else
			System.out.println("Not Uppercase");
		
		for(int i = 0; i < str.length(); i++) {
			
			int c = (int)str.charAt(i);
			
			if(c >= 65 && c <= 90)
				upper++;
			else if(c >= 97 && c <= 122)
				lower++;
			else if(c >= 48 && c <= 57)
				digit++;
			else if(c == 32)
				space++;
			else
				special++;
		}
		System.out.println("Counts of: ");
		System.out.println("UPPERCASE:" + upper + "\tlowercase:" + lower+ "\tDigit: " + digit+
				"\tWhitespace: " + space+ "\tSpecial: " + special);
		
	}
}
