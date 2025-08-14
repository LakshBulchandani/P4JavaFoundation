package com.dev.collectionsdemo;

import java.util.Arrays;

public class ArraysDemo {

	public static void main(String[] args) {
		
		int[] array = {1, 22, 3 , 45, 56, 6, 10, 55, 62, 11};
		int[] array1 = {1, 22, 3 , 45, 56, 6, 10, 55, 62, 11};
		
		boolean equals = Arrays.equals(array, array1);
		System.out.println(equals);
		
		Arrays.sort(array);
		for(int i = 0; i < array.length; i++)
			System.out.print(array[i] + " ");
		
		System.out.println();
		
		int[] copyArray = Arrays.copyOf(array1, array1.length);
		for(int i: copyArray)
			System.out.print(i + " ");
		
		System.out.println();
		
		
	}
		
}
