package com.dev.stringreferencedatatype;

public class Duplicates {

	public static void main(String[] args) {
		
		String str = "I can can I do this Do do this do do this this";
		System.out.println("Original Sentence: "+ str);
		String[] strArray = str.split(" ");
		String[] strResult = new String[strArray.length];
		int j = 0, flag = 0;
		strResult[j++] = strArray[0];
		
		for(int i = 1; i < strArray.length; i++) {
			for(int k = 0; k < j; k++) {
				if((strResult[k].equalsIgnoreCase(strArray[i]))) {
					flag = 0;
					break;
				}
				else 
					flag = 1;

			}
			if(flag == 1)
				strResult[j++] = strArray[i];
		}	
		System.out.print("Sentence After Removing Duplicate Words: ");
		for(int i = 0; i < j; i++) {
			System.out.print(strResult[i] + " ");
		}
	}
}
