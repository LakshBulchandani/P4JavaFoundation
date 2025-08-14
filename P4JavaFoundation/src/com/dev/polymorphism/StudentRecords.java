package com.dev.polymorphism;

public class StudentRecords {
	private String studentName;
	private int studentAge;
	private String major;
	
	public StudentRecords() {
		
	}
	public StudentRecords(String studentName) {
		this.studentName = studentName;
	}
	public StudentRecords(String studentName, int studentAge) {
		this(studentName);
		this.studentAge = studentAge;
	}
	public StudentRecords(String studentName, int studentAge, String major) {
		this(studentName, studentAge);
		this.major = major;
	}
	public void viewRecords() {
		System.out.println("Name: " + studentName + "\tAge: " + studentAge + "\tMajor: " + major);
	}
	
	public static void main(String[] args) {
		StudentRecords sr = new StudentRecords();
		sr.viewRecords();
		
		StudentRecords sr1 = new StudentRecords("Jim");
		sr1.viewRecords();
		
		StudentRecords sr2 = new StudentRecords("Jim", 25);
		sr2.viewRecords();
		
		StudentRecords sr3 = new StudentRecords("Jim", 25, "Computer Science");
		sr3.viewRecords();
	}
}
