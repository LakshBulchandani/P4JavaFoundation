package com.dev.exceptiondemo;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayOfProducts extends Product{

	public ArrayOfProducts(int pid, String pName, int unitPrice, int quantity, int stock) {
		super(pid, pName, unitPrice, quantity, stock);
	}
	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		ArrayList<ArrayOfProducts> arrProd = new ArrayList<>();
		ArrayOfProducts p1 = new ArrayOfProducts(123, "pen", 100, 10, 5);
		ArrayOfProducts p2 = new ArrayOfProducts(456, "paper", 200, 20, 5);
		ArrayOfProducts p3 = new ArrayOfProducts(789, "marker", 300, 30, 3);
		
		arrProd.add(p1);
		arrProd.add(p2);
		arrProd.add(p3);
		int total = p1.getTotal() + p2.getTotal() + p3.getTotal();
		System.out.println("Total:" +total);
	}

}