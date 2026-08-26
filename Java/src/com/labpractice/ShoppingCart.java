package com.labpractice;

import java.util.Scanner;

public class ShoppingCart {

	static String storeName = "Jumper Mein Bumper";
	static Scanner sc = new Scanner(System.in);

	String customerName;
	String productName;
	double price;
	int quantity;

	 

	public static void main(String[] args) {
		
		ShoppingCart userCart = new ShoppingCart();
		
		System.out.println("Enter Customer Name : ");
		String customerName = sc.nextLine();
		System.out.println("Enter Product Name : ");
		String productName = sc.nextLine();
		System.out.println("Enter Product Price : ");
		double price = sc.nextDouble();
		System.out.println("Enter Quantity : ");
		int quantity = sc.nextInt();

		 userCart.customerName=customerName;

		userCart.addProducts(productName, price, quantity);

		userCart.displayCart();

	}

	private void displayCart() {

		System.out.println("------------------------------------------");
		System.out.println("Store Name : " + storeName);
		System.out.println("Customer Name : " + customerName);
		System.out.println("Product Name : " + productName);
		System.out.println("Price : " + price);
		System.out.println("Quantity : " + quantity);
		System.out.println("Total Discount : " +totalDiscount());
		System.out.println("Total Amount : " + totalAmount());
		System.out.println("------------------------------------------");
	}

	private double totalAmount() {

		double totalAmount = price * quantity-totalDiscount(); 

		return totalAmount;
	}

	private double totalDiscount() {
		return 500;
	}

	private void addProducts(String productName, double price, int quantity) {

		this.productName = productName;
		this.price = price;
		this.quantity = quantity;

	}

}
