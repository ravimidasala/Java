package com.arrays;

import java.util.Scanner;

public class EvenCountInANumber {
	
	private int evenCount(int n){   
		int count = 0; 
		while (n > 0) {
			int lastDigit = n % 10;
			 if(lastDigit%2==0)
				 count++;
			n /= 10;
		}
		return count;
	}
	
	void main() {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter NUmber: ");
		int N = sc.nextInt();
		System.out.println("Total Even Numbers in "+N+" : "+evenCount(N));
		
		sc.close();
	}
}
