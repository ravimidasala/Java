package com.arrays;

import java.util.ArrayList;
import java.util.Arrays;

/*
 
  Write a Java Program to Merge the two integer Arrays Using Third Array 
  establish the dynamic behaviour. 
	
	input :- int[] A={1,2,3,4};
			 int[] B=(5,6,7);
	output: - [1,2,3,4,5,6,7] 
 
 * */

public class MergeTwoArrays {

	public static void main(String[] args) {
		 
		ArrayList<Integer> arr1=new ArrayList<>(Arrays.asList(1,3,4));
		ArrayList<Integer> arr2=new ArrayList<>(Arrays.asList(5,6,7));
		
		mergeTwoArrays(arr1,arr2);

	}

	private static void mergeTwoArrays(ArrayList<Integer> arr1, ArrayList<Integer> arr2) {
		 
		ArrayList<Integer> arr3=new ArrayList<>();
		
		for(int i=0;i<arr1.size();i++) {
			arr3.add(arr1.get(i));
		}
		
		for(int i=0;i<arr2.size();i++) {
			arr3.add(arr2.get(i));
		}
		
		System.out.println(arr3);
		
	}

}
