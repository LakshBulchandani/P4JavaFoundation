package com.dev.stringreferencedatatype;

import java.util.Objects;

public class UniversityES {
	
	private String studentName;
	private int studentID;
	private String department;
	private int age;
	
	public UniversityES(String studentName, int studentID, String department, int age) {
		super();
		this.studentName = studentName;
		this.studentID = studentID;
		this.department = department;
		this.age = age;
	}
	
	public int getStudentID() {
		return studentID;
	}

	@Override
	public int hashCode() {
		return Objects.hash(studentID)+studentName.hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		if(this==obj)
			return true;
		else if(obj == null)
			return false;
		else if(getClass() != obj.getClass())
			return false;
		UniversityES otherObj = (UniversityES)obj;
		return  Objects.equals(studentID, otherObj.studentID);
	}

	@Override
	public String toString() {
		return studentName + " " + studentID + " " + department + " " + age;
	}
	
	public static void main(String[] args) {
		UniversityES u1 = new UniversityES("Jamie", 111, "Computer", 21);
		System.out.println("Student Information: " + u1.toString());
		System.out.println("Student Hash: " + u1.hashCode());
		System.out.println();
		
		UniversityES u2 = new UniversityES("Jamie", 111, "Computer", 21);
		System.out.println("Student Information: " +u2.toString());
		System.out.println("Student Hash: " +u2.hashCode());
		System.out.println();
		
		UniversityES u3 = new UniversityES("Jame", 333, "Computer", 22);
		System.out.println("Student Information: " +u3.toString());
		System.out.println("Student Hash: " +u3.hashCode());
		System.out.println();
		
		if(u1.equals(u2)) {
			System.out.println(u1.getStudentID() + " ID Already Exists in Database");
		}
		if(u2.equals(u3)) {
			System.out.println(u1.getStudentID() + " ID Already Exists in Database");
		}
		if(u1.equals(u3)) {
			System.out.println(u1.getStudentID() + " ID Already Exists in Database");
		}
	}

}
