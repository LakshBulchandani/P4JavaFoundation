package com.dev.exceptiondemo;

interface In6 {
	public void show();
}
@FunctionalInterface
interface In1 {
	public void show(int amt);
}
@FunctionalInterface
interface In2 {
	public String show(String eName);
}
@FunctionalInterface
interface In3 {
	public int show(int amt);
}
@FunctionalInterface
interface In4 {
	public int show(int amt, int price);
}
@FunctionalInterface
interface In5 {
	public void show(int amt, int price);
}
public class C {
	public static void main(String[] args) {
		//int amt = 999;
		
		//Anonymous Fucntion
		In1 i1 = new In1() {
		@Override
		public void show(int amt) {
			System.out.println("Amount to be paid: "+amt);
			
			}
		};
		i1.show(999);
		
		//Lambda Exp - no args
		In2 i2 = (eName) -> {
			return eName;
		};
		System.out.println(i2.show("Laksh"));
		
		//Lambda Exp - 1 arg
		In3 i3 = (amt) -> {
			return amt;
		};
			System.out.println(i3.show(999));
		
		//Lambda Exp - 2 arg with return
		In4 i4 = (amt, price) -> {
			return amt+price;
		};
			System.out.println(i4.show(999,345));
		
			
		//Lambda Exp - 2 arg no return
		In5 i5 = (amt, price) -> {
			System.out.println(amt-price);
			};
			i5.show(999,345);
		
		//Lambda Exp - No args no return	
		In6 i6 = () -> {
			System.out.println("No arguments Lambda Expression");
			};
			i6.show();
			
	}
}
