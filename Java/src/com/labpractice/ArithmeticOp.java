package com.labpractice;

import java.util.Scanner;

public class ArithmeticOp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArithmeticOp ao = new ArithmeticOp();
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter First Value: ");
		int a = sc.nextInt();
		System.out.println("Enter Second Value: ");
		int b = sc.nextInt();

		System.out.println("Addition of " + a + " & " + b + " : " + ao.addition(a, b));

	}

	private int addition(int a, int b) {

		int result = a + b;

		System.out.println("substraction Of " + result + " & " + b + " : " + substrction(result, b));

		return result;

	}

	private int substrction(int a, int b) {

		int result = a > b ? (a - b) : (b - a);

		System.out.println("Multiplication Of " + result + " & " + b + " : " + multiplication(result, b));

		return result;

	}

	private int multiplication(int a, int b) {

		int result = a * b;

		System.out.println("Division Of " + result + " & " + b + " : " + division(result, b));
		return result;

	}

	private int division(int a, int b) {

		int result = a / b;

		return result;

	}

}
