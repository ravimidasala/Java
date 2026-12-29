package com.loops;

import java.util.Arrays;

public class ForLoopDemo {

	public static void main(String[] args) {
		
		int[] arr= {12,45,85,6,9,3};
		
		System.out.println("Array without loop: "+Arrays.toString(arr));
			
		System.out.println();
		
		System.out.println("using normal for loop");
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
		
		System.out.println();

		System.out.println("using for-each loop");
		for(int num:arr) {
			System.out.print(num+" ");
		}
		
		
		
	}

}
