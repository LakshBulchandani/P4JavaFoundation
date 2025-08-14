package com.dev.InheritanceDemo;

public class PrintedBook extends Book {

	private String shelfLocation;
	
	public PrintedBook(String title, String author, String iSBN, String shelfLocation) {
		super(title, author, iSBN);
		this.shelfLocation = shelfLocation;
	}
	public void borrow() {
		System.out.println("Borrowed Book " + getTitle() + " From Shelf " + shelfLocation);
	}
}
