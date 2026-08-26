package com.labpractice;

public class RestaurantTable {

	static String restaurantName="Mc Donald";
	int tableNumber;
	int seats;
	String reserved="Not Reserved";
	
	void reserveTable() {
		reserved="Reserved";
	}
	
	void cancelReservation() {
		reserved="Not Reserved";
	}
	
	void displaytableDetails() {
		
		System.out.println("Restaurant Name : "+RestaurantTable.restaurantName);
		System.out.println("Table Number : "+tableNumber);
		System.out.println("Seats : "+seats);
		System.out.println("Reservation Status : "+reserved);
		
	}
	
	static void displayRestaurantaName() {
		
		 System.out.println("Restaurant Name : "+RestaurantTable.restaurantName);
	}
	
	static void changeRestaurantName() {
		RestaurantTable.restaurantName="KFC";
	}
	
	static void showTables(RestaurantTable first,RestaurantTable second) {
		
		first.displaytableDetails();
		System.out.println("----------------------------");
		second.displaytableDetails();
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RestaurantTable rt1= new RestaurantTable();
		rt1.tableNumber=1;
		rt1.seats=4;
		rt1.reserveTable();
		rt1.displaytableDetails();
		
		RestaurantTable rt2= new RestaurantTable();
		rt2.tableNumber=2;
		rt2.seats=3;
		rt2.reserveTable();
		RestaurantTable.changeRestaurantName();
		rt2.displaytableDetails();
		
		rt1.cancelReservation();
		
		System.out.println("***************************");
		RestaurantTable.showTables(rt1,rt2);
		System.out.println("***************************");

	}

}
