package com.dev.InheritanceDemo;

public class TestBook {

	public static void main(String[] args) {
		
		Book b = new Book("Harry Potter", "JK Rowling", "5005");
		b.displayInfo();
		System.out.println();
		
		EBook eb = new EBook("1984", "George Orwell", "5008", 6.85);
		eb.displayInfo();
		eb.download();
		System.out.println();
		
		PrintedBook pb = new PrintedBook("Hamlet", "William Shakespeare", "6035", "5A");
		pb.displayInfo();
		pb.borrow();
		
	}

}
