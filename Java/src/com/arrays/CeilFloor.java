package com.arrays;

import java.util.Arrays;

public class CeilFloor {

	public static void main(String[] args) {
		 
		 int[] arr= {36,45,78,66,99};
		 
		 for(int i=0;i<arr.length;i++) {
			 
			 if(lastDigit(arr[i])<=5) {
				 arr[i]=arr[i]-lastDigit(arr[i]);
			 }else {
				 arr[i]=arr[i]+(10-lastDigit(arr[i]));
				 
			 }
			 
		 }

		 System.out.println(Arrays.toString(arr));

	}

	private static int lastDigit(int e) {
	 
		return e%10;
	}

}
