package com.arrays;

import java.util.Scanner;

public class AutoMorphic {

	void main() {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a number : ");
		int N = sc.nextInt();

		if (isAutoMorphic(N))
			System.out.println(N + " is an automorphic number ");
		else
			System.out.println(N + " is not an automorphic number ");

		sc.close();
	}

	private boolean isAutoMorphic(int n) {

		int squareOfN = n * n;

		int numberOfDigits = numberSize(n);
		System.out.println("square of " + n + " is : " + squareOfN);
		return n == squareOfN % (int)Math.pow(10, numberOfDigits);
		 
	}

	private int numberSize(int n) {

		int count = 0;

		while (n != 0) {

			count++;
			n /= 10;

		}

		return count;
	}

}
