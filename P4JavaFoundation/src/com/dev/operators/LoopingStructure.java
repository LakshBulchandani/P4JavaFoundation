package com.dev.operators;

public class LoopingStructure {

	public static void main(String[] args) {

		for(int i = 0; i <= 10; i++) {
			System.out.println(i);
		}
		
		int flag = 0;
		while(flag <= 10) {
			System.out.println(flag);
			flag++;
		}
		
		int flag1 = 0;
		do {
			System.out.println(flag1);
			flag1++;
		}while(flag1 <= 10);
	}

}
