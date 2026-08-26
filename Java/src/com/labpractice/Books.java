package com.labpractice;

import java.util.Scanner;

public class Books {
		
	String bookName;
	String authorName;
	int bookId;
	boolean isAvailable;
	
	public void booksEntry() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Book ID : ");
		bookId=sc.nextInt();
		sc.nextLine();
		
		System.out.println("Enter Book Name : ");
		bookName=sc.nextLine();
		
		System.out.println("Enter Author Name : ");
		authorName=sc.nextLine();
		
		System.out.println("Enter Status : ");
		isAvailable=sc.nextBoolean();
		
		sc.close();
	}
	
	void displayBookDetails() {
		System.out.println("Library Name : "+CentralLibrary.llibraryName);
		System.out.println("Librarian Name : "+CentralLibrary.librarianName);
		System.out.println("Book ID : "+bookId);
		System.out.println("Book Title : "+bookName); 
	}
	
	void issueBook() {
		if(isAvailable) {
			displayBookDetails();
		}else {
			System.out.println(bookId+" is not Available.");
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Books b1= new Books();
		b1.booksEntry();
		b1.issueBook();
	}

}
