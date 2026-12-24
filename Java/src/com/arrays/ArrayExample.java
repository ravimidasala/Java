package com.arrays;

import java.util.Arrays;

public class ArrayExample {
	
	void main() {
		
		int[] arr= {1,2,3,4,5};
		
		arr[0]=8;
		
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
		System.out.println(arr);
		System.out.println( Arrays.toString(arr));
		
	}

}
