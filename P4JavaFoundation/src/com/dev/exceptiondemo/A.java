package com.dev.exceptiondemo;

public class A {

	public static void main(String[] args) {
		try {
			/*int i = 9, j = 0, k;
			k = i/j;
			System.out.println(k);
			String s = null;
			System.out.println(s.length());
			String s = "Veera";
			int i = Integer.parseInt(s);
			System.out.println(i);*/
			int ar[] = {5,1,3,2};
			System.out.println(ar[4]);
			
		}
		catch(ArrayIndexOutOfBoundsException n) {
			n.printStackTrace();
			System.out.println("catch 1");
		}
		catch(NullPointerException n) {
			n.printStackTrace();
			System.out.println("catch 2");
		}
		catch(ArithmeticException n) {
			n.printStackTrace();
			System.out.println("catch 3");
		}
		catch(NumberFormatException n) {
			n.printStackTrace();
			System.out.println("catch 4");
		}
		catch(Exception n) {
			n.printStackTrace();
			System.out.println("catch 5");
		}
		finally {
			System.out.println("finally");
		}
		
	}

}
