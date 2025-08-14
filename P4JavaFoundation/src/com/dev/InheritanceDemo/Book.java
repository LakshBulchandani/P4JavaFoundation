package com.dev.InheritanceDemo;

public class Book {
	private String title;
	private String author;
	private String ISBN;
	
	public Book(String title, String author, String iSBN) {
		this.title = title;
		this.author = author;
		ISBN = iSBN;
	}

	public String getTitle() {
		return title;
	}



	public void displayInfo() {
		System.out.println("Title: " + title + "\tAuthor: " + author + "\tISBN: " + ISBN);
	}
}
