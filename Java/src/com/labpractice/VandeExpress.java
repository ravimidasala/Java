package com.labpractice; 

public class VandeExpress {
	
	static int totalTicketsBought;
	static double amount;
	static double price=500;
	
	static {
		
		System.out.println("Welcome To Vande Bharat Express Thank You for Choosing us.");
		
	}
	
	String passengerName;
	int passengerAge;
	String source;
	String destination;
	int numberOfTickets;
	double ticketAmount;
	
	static void ticketCounter() {
		
		System.out.println("Total Tickets Booked : "+totalTicketsBought);
		System.out.println("Total Amount Collected : "+amount);
	}
	
	void bookTicket() { 
		
	    ticketAmount=numberOfTickets*price;
		totalTicketsBought+=numberOfTickets;
		amount+=ticketAmount; 
		
		displayBookingDetails();
	}
	
	void displayBookingDetails() {
		
		System.out.println("******** Booking Details ********");
		System.out.println("Passenger Name : "+passengerName);
		System.out.println("Passenger Age : "+passengerAge);
		System.out.println("Journey : "+source+" To "+destination); 
		System.out.println("Total Tickets : "+numberOfTickets);
		System.out.println("Total Amount : "+ticketAmount);
		System.out.println("*********************************");
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		VandeExpress p1 = new VandeExpress();
		p1.passengerName="Guru";
		p1.passengerAge=45;
		p1.source="Secunderabad";
		p1.destination="Visakhapatnam";
		p1.numberOfTickets=3;
		p1.bookTicket(); 
		
		System.out.println();
		
		VandeExpress p2 = new VandeExpress();
		p2.passengerName="Giri";
		p2.passengerAge=24;
		p2.source="Secunderabad";
		p2.destination="Vijayawada";
		p2.numberOfTickets=5;
		p2.bookTicket(); 
		
		ticketCounter();
		
		
	}

}
