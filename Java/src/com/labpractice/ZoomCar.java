package com.labpractice;

import java.util.Scanner;

public class ZoomCar {

	static Scanner sc = new Scanner(System.in);
	int rentedDays;
	static {
		System.out.println("Welcome To Zoom Car Rentals");
	}

	public static void main(String[] args) {

		ZoomCar zc = new ZoomCar();

		int daysRented = zc.rentedDays();
		double baseTotal = zc.totalBase(daysRented);
		System.out.println("Company : " + zc.companyName());

		System.out.println("Total Base for "+daysRented
				+" days : " + baseTotal);
		System.out.println("Rent Per Day : " + rentPerDay());
		System.out.println("Insurence Fee : " + zc.insurenceFee());
		System.out.println("Total Cost : " + zc.totalCost(baseTotal));

	}

	static double rentPerDay() {
		return 1500;
	}

	private int rentedDays() {
		System.out.print("Enter No.Of Rented days: ");
		rentedDays = sc.nextInt();
		return rentedDays;
	}

	double totalCost(double baseTotal) {

		return baseTotal + insurenceFee();
	}

	double insurenceFee() {
		return 500;
	}

	double totalBase(int daysRented) {

		return daysRented * rentPerDay();
	}

	String companyName() {

		return "DOOMS DAY";
	}

}
