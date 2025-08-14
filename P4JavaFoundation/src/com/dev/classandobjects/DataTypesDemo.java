package com.dev.classandobjects;

public class DataTypesDemo {
	
	//class variables: static keyword in variable declaration 
	static byte b = 127;
	static short sh = 32767;
	static int i = 2000000000; 
	static long l = 2000000000000000000L;
	static float f = 2e+30f;
	static double d = 2e+64;
	static boolean bo = true;
	static char ch = 'f';
	
	//Non static or instance variable
	byte b1;
	short sh1;
	int i1; 
	long l1;
	float f1;
	double d1;
	boolean bo1;
	char ch1;
	Employee emp;
	public static String str;
	
	//local variable at the method signature
	public void demoMethod(int x, int y) {
		int i;
		int k;
		
		System.out.println();
	}
	
	public static void main(String[] args) {
		
		System.out.println(b);
		System.out.println(sh);
		System.out.println(i);
		System.out.println(l);
		System.out.println(f);
		System.out.println(d);
		System.out.println(bo);
		System.out.println(ch);
		System.out.println();
		System.out.println(str);
		System.out.println();
		
		DataTypesDemo dtd = new DataTypesDemo();
		
		System.out.println(dtd.b1);
		System.out.println(dtd.sh1);
		System.out.println(dtd.i1);
		System.out.println(dtd.l1);
		System.out.println(dtd.f1);
		System.out.println(dtd.d1);
		System.out.println(dtd.bo1);
		System.out.println(dtd.ch1);
		System.out.println();
		System.out.println(dtd.emp);
	}
}
