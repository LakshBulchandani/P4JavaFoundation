package com.dev.arrays;

import java.util.Arrays;

public class SingleDimensionArray {

	public static void main(String[] args) {
		int arr[] = new int[4];
		
		//int i[] = {100,200,300};
		//int []i1 = {10,20};
		//int[] i2 = {};
		
		arr[0] = 100;
		arr[1] = 200;
		arr[2] = 300;
		arr[3] = 400;
		
		System.out.println(arr.length);
		for(int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}
		
		System.out.println();
		String str[] = {"Smith", "Alan", "Jones", "Stancy", "Sarah"};
		System.out.println("Length of the string array is: "+str.length);
		
		//Advanced for loop
		for(String s : str) {
			System.out.println(s);
		}
		
		System.out.println();
		Arrays.sort(str);
		for(String s : str) {
			System.out.println(s);
		}
	}

}
