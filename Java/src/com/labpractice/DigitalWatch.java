package com.labpractice;

public class DigitalWatch {

	String brandName;
	static String watchType = "Digital Watch";
	int hours;
	int minutes;
	int seconds;
	double price;

	static int roundUpMinuteOrSecond(int value) {
		return value % 60;
	}

	static int roundUpHour(int value) {
		return value % 24;
	}

	public DigitalWatch(String brandName, int hours, int minutes, int seconds, double price) {

		this.brandName = brandName;
		this.hours = roundUpHour(hours);
		if (roundUpMinuteOrSecond(minutes) == 0) {
			this.hours += 1;
		}
		this.minutes = roundUpMinuteOrSecond(minutes);
		if (roundUpMinuteOrSecond(seconds) == 0) {
			this.minutes += 1;
		}
		this.seconds = roundUpMinuteOrSecond(seconds);
		this.price = price;

	}

	public void displayTime() {

		System.out.println(hours + "." + minutes + "." + seconds);
	}

	public void updateHour() {
		hours++;
		hours = roundUpHour(hours);
		System.out.println("updated Hour To : ");
		displayTime();
	}

	public void updateMinutes() {
		minutes += 5;
		minutes = roundUpMinuteOrSecond(minutes);
		System.out.println("updated Minutes To : ");
		displayTime();
	}

	public void displayWatchDetails() {

		System.out.println("Brand : " + brandName);
		System.out.println("Watch Type : " + watchType);
		System.out.println("Price : " + price);

	}

	public static void main(String[] args) {

		System.out.println(DigitalWatch.watchType);

		DigitalWatch dw1 = new DigitalWatch("fastrak",8,25,22,1500);
		
		dw1.displayTime();
		dw1.displayWatchDetails();
		dw1.updateHour();
		dw1.updateMinutes();

		System.out.println("............................................");

		DigitalWatch dw2 = new DigitalWatch("fossil", 24, 60, 60, 2000);

		dw2.displayTime();
		dw2.displayWatchDetails();
		dw2.updateHour();
		dw2.updateMinutes();

	}
	
//	24.1.0
//	Brand : fossil
//	Watch Type : Digital Watch
//	Price : 2000.0
//	updated Hour To : 
//	1.1.0
//	updated Minutes To : 
//	1.6.0

}
