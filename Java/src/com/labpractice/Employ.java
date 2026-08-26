package com.labpractice;

public class Employ {

	String employeeName;
	String companyName;
	double salary;

	Employ(String employeeName, String companyName, double salary) {

		this.employeeName = employeeName;
		this.companyName = companyName;
		this.salary = salary;

	}

	void display() {
		System.out.println("------------------------------");
		System.out.println("Employee Name : " + employeeName);
		System.out.println("Company Name : " + companyName);
		System.out.println("Salary : " + salary);
	}

	public static void main(String[] args) {

		Employ e = new Employ("Navdeep", "Amazon", 6000000);
		e.display();

	}

}
