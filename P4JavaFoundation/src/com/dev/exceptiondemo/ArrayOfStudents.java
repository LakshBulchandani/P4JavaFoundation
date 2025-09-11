package com.dev.exceptiondemo;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayOfStudents {
	int sId;
	String sName;
	int marks1; 
	int marks2;
	int marks3;
	int total;
	double avg;
	boolean failed = false;
	public int getTotal() {
		return total;
	}
	public String getsName() {
		return sName;
	}
	public void setsName(String sName) {
		this.sName = sName;
	}
	public double getAvg() {
		return avg;
	}
	
	public boolean isFailed() {
		return failed;
	}
	public ArrayOfStudents(int sId, String sName, int marks1, int marks2, int marks3) {
		super();
		this.sId = sId;
		this.sName = sName;
		this.marks1 = marks1;
		this.marks2 = marks2;
		this.marks3 = marks3;
		if(this.marks1 >= 35 && this.marks2 >= 35 && this.marks3 >= 35) {
			total = calculateTotal();
			avg = calculateAvg();
		}
		else {
			failed = true;
		}
		
	}
	
	public int calculateTotal() {
		return this.marks1 + this.marks2 + this.marks3;
	}
	
	public double calculateAvg() {
		return this.total/3.0;
	}
	
	public static void main(String[] args) {
		ArrayList<ArrayOfStudents> arrStud = new ArrayList<>();
		ArrayOfStudents s1 = new ArrayOfStudents(123, "Jamie", 80, 78, 95);
		ArrayOfStudents s2 = new ArrayOfStudents(456, "Kim", 55, 67, 35);
		ArrayOfStudents s3 = new ArrayOfStudents(789, "Jane", 35, 35, 35);
		ArrayOfStudents s4 = new ArrayOfStudents(789, "Smith", 34, 35, 35);
		
		arrStud.add(s1);
		arrStud.add(s2);
		arrStud.add(s3);
		arrStud.add(s4);
		
		Iterator<ArrayOfStudents> iterator = arrStud.iterator();
		while(iterator.hasNext()) {
			ArrayOfStudents next = iterator.next();
				if(!next.isFailed()) {
					System.out.println("Total Marks For " +next.getsName()+": "+next.getTotal());
					System.out.println("Average Marks For " +next.getsName()+": "+next.getAvg());
					double avg = next.getAvg();
					if(avg >= 60)
						System.out.println("Class 1");
					else if(avg >= 50 && avg < 60)
						System.out.println("Class 2");
					else
					System.out.println("Class 3");
				System.out.println();
			}
				else
					System.out.println(next.getsName()+ " Failed in one or more subject(s)");
		}
	}
}
