package com.dev.InheritanceDemo;

public class EBook extends Book {

	private double fileSize;
	
	public EBook(String title, String author, String iSBN, double fileSize) {
		super(title, author, iSBN);
		this.fileSize = fileSize;
	}
	
	public void download() {
		System.out.println("Downloaded Book Titled " + getTitle() + " and File Size " +fileSize + " MB");
	}
    
}
