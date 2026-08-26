package com.labpractice;

public class Employee {

	static String companyName = "Suntech Solutions";
	static String companyLocation = "Hi-Tech city";

	static {
		System.out.println("Welcome to SunTech Solutions!Employee HRMS Portal");
	}

	public Employee(String employeeName, int employeeId, String designation, String department, double salary,
			String remoteLocation) {

		this.employeeName = employeeName;
		this.employeeId = employeeId;
		this.designation = designation;
		this.department = department;
		this.salary = salary;
		this.remoteLocation = remoteLocation;
	}

	String employeeName;
	int employeeId;
	String designation;
	String department;
	double salary;
	String remoteLocation;

	public void displayEmployeeDetails() {

		System.out.println("Company Name : " + Employee.companyName);
		System.out.println("Company Location : " + Employee.companyLocation);
		System.out.println("Employee Name : " + employeeName);
		System.out.println("Employee ID : " + employeeId);
		System.out.println("Designation : " + designation);
		System.out.println("Salary: " + salary);
		System.out.println("Location : " + remoteLocation);
	}

	void promoteEmployee(String newDesignation) {
		designation = newDesignation;
	}

	public void updatesalary() {
		salary += 5000;
		System.out.println("Salary updated to : " + salary);
	}

	public void updateEmpLoyeeLocation(String newLocation) {
		remoteLocation = newLocation;
		System.out.println("Location updated to : " + newLocation);
	}

	public static void main(String[] args) {

		Employee e1 = new Employee("qureshi", 125, "Team Lead", "Developer", 35000, "gachibowli");
		e1.displayEmployeeDetails();
		System.out.println("------------------------------------");
		e1.promoteEmployee("Manger");
		e1.updatesalary();
		e1.updateEmpLoyeeLocation("Bangalore");
		System.out.println("------------------------------------");
		e1.displayEmployeeDetails();

	}

}
