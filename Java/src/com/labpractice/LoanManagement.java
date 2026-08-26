package com.labpractice;

import java.util.Scanner;

public class LoanManagement {

	protected String customerName;
	protected double loanAmount;
	protected int interestRate;
	protected int loanTenure;

	public LoanManagement(String customerName, double loanAmount, int interestRate, int loanTenure) {

		this.customerName = customerName;
		this.loanAmount = loanAmount;
		this.interestRate = interestRate;
		this.loanTenure = loanTenure;

	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Customer Name : ");
		String customerName = sc.nextLine();
		System.out.println("Enter Loan Amount : ");
		double loanAmount = sc.nextDouble();
		System.out.println("Enter Interest Rate : ");
		int interestRate = sc.nextInt();
		System.out.println("Enter Loan Tenure : ");
		int loantenure = sc.nextInt();

		LoanManagement lm1 = new LoanManagement(customerName, loanAmount, interestRate, loantenure);

		double interest = lm1.calculateInterest(loanAmount, interestRate);

		double totalAmount = lm1.calculateTotalAmount(interest);

		double monthlyEMI = lm1.calculateMonthlyEmi(totalAmount);
		lm1.displayLoanSummery(interest, totalAmount, monthlyEMI);
		
		sc.nextLine();
		
		LoanManagement lm2 = new LoanManagement(customerName, loanAmount, interestRate, loantenure);
		System.out.println("Enter Customer Name : ");
		customerName = sc.nextLine();
		System.out.println("Enter Loan Amount : ");
		loanAmount = sc.nextDouble();
		System.out.println("Enter Interest Rate : ");
		interestRate = sc.nextInt();
		System.out.println("Enter Loan Tenure : ");
		loantenure = sc.nextInt();
		
		
		
		sc.close();

	}

	private void displayLoanSummery(double interest, double totalAmount, double monthlyEMI) {

		System.out.println("----------Loan Summery----------");

		System.out.println("Customer Name : " + customerName);
		System.out.println("Loan Amount : " + loanAmount);
		System.out.println("Interest Rate : " + interestRate + "%");
		System.out.println("Loan Tenure : " + loanTenure);
		System.out.printf("Total Interest : %.2f%n" + interest);
		System.out.printf("Total Amount : %.2f%n" + totalAmount);
		System.out.printf("Monthly EMI : %.2f%n" + monthlyEMI);

		System.out.println("--------------------------------");

	}

	private double calculateMonthlyEmi(double totalAmount) {

		return totalAmount / (12 * loanTenure);
	}

	private double calculateTotalAmount(double simpleInterest) {

		return loanAmount + simpleInterest;
	}

	private double calculateInterest(double loanAmount, int interestRate) {

		return (loanAmount * loanTenure * interestRate) / 100;
	}

}
