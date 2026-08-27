package com.labpractice;

 

class Vehicle {
	String type;

	public Vehicle(String type) {
		this.type = type;
	}
}

class Car extends Vehicle {
	String brand;
	double price;

	public Car(String type, String brand, double price) {
		
		super(type);
		this.brand = brand;
		this.price = price;
		
	}
}

class ElectricCar extends Car {

	int batteryCapacity;

	public ElectricCar(String type, String brand, double price, int batteryCapacity) {
		super(type, brand, price);
		this.batteryCapacity = batteryCapacity;
	}

	public static void main(String[] args) {
		ElectricCar ec1 = new ElectricCar("Electric", "TATA", 450000.00, 10000);
		ec1.display();
	}

	void display() {
		System.out.println("------ Vehicle Details ------");
		System.out.println("Car Type : " + type);
		System.out.println("Brand : " + brand);
		System.out.println("Price : " + price);
		System.out.println("Battery Capacity : " + batteryCapacity);
	}
}
