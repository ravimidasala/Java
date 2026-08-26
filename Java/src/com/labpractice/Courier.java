package com.labpractice;

public class Courier {
	
	static {
		System.out.println("welcome to quickship courier.");
	}
	
	static int totalAmountCollectd;
	static int totalWeight;
	static int totalCouriers;

	
	String courierName;
	int courierId;
	String source;
	String destination;
	int weight;
	double deliveryAmount;
	int pricePerKg=100;
	
	public Courier(String courierName,int courierId ,String source,String destination,
			int weight) {
		
		this.courierName=courierName;
		this.courierId=courierId;
		this.source=source;
		this.destination=destination;
		this.weight=weight; 
		
	}
	
	void bookCourier() {
		totalCouriers+=1; 
		deliveryAmount=weight*pricePerKg;
		totalAmountCollectd+=deliveryAmount;
		totalWeight+=weight;
		
	}
	
	void displayCourierDetails() {
		
		System.out.println("Courier Name : "+courierName);
		System.out.println("Courier Id : "+courierId);
		System.out.println("Delivery From "+source+" To "+destination);
		System.out.println("Weight : "+weight);
		System.out.println("Total Amount : "+deliveryAmount);
		
	}
	
	static void displayTodayCollection() {
		
		System.out.println("Total Amount collected : "+totalAmountCollectd);
		System.out.println("Total weight : "+totalWeight);
		System.out.println("Total Couriers : "+totalCouriers);
		
	}
	
	public static void main(String[] args) {

		Courier c1 = new Courier("Ram",101,"HYD","VJD",25);
		c1.bookCourier();
		c1.displayCourierDetails();
		
		System.out.println();
		System.out.println("**************************");
		System.out.println();
		
		Courier c2 = new Courier("Rani",101,"HYD","VSKP",12);
		c2.bookCourier();
		c2.displayCourierDetails();
		
		System.out.println();
		System.out.println("==============================");
		displayTodayCollection();
		System.out.println("==============================");
		
		
		 

	}

}
