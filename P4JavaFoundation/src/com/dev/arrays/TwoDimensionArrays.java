package com.dev.arrays;

public class TwoDimensionArrays {

	public static void main(String[] args) {
		
		int intArr[][] = new int[3][2];
		intArr[0][0] = 100;
		intArr[1][0] = 200;
		intArr[2][0] = 300;
		
		intArr[0][1] = 1000;
		intArr[1][1] = 2000;
		intArr[2][1] = 3000;
		
		System.out.println(intArr.length); //rows
		System.out.println(intArr[0].length); //cols
		
		for(int i = 0; i < intArr.length; i++) {
			for(int j = 0; j < intArr[i].length; j++)
				System.out.println(intArr[i][j]);
		}
		System.out.println();
		
		String categorySearch[][] = new String[3][2];
		categorySearch[0][0] = "Books";
		categorySearch[0][1] = "Da Vinci Code";
		
		categorySearch[1][0] = "Electronics";
		categorySearch[1][1] = "Mobile Phone";
		
		categorySearch[2][0] = "Appliances";
		categorySearch[2][1] = "Mixer";
		
		System.out.println(categorySearch.length); //rows
		System.out.println(categorySearch[0].length); //cols
		
		for(int i = 0; i < categorySearch.length; i++) {
			for(int j = 0; j < categorySearch[i].length; j++)
				System.out.print(categorySearch[i][j] + ", ");
			System.out.println();
		}
		
		System.out.println();
		
		Object objArr[][] = new Object[5][1];
		objArr[0][0] = "Kim Smith";
		objArr[1][0] = 111;
		objArr[2][0] = 334.56;
		objArr[3][0] = 'M';
		objArr[4][0] = true;
		
		System.out.println(objArr.length); //rows
		System.out.println(objArr[0].length); //cols
		
		for(int i = 0; i < objArr.length; i++) {
			for(int j = 0; j < objArr[i].length; j++)
				System.out.println(objArr[i][j]);
		}
		System.out.println();
	}

}
