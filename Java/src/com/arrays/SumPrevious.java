package com.arrays;

import java.util.Arrays;

public class SumPrevious {

	public static void main(String[] args) {
		 
		int[] arr= {1,2,3,4,5}; 
		int[] res=new int[arr.length];
		
		res[0]=arr[1];
		
		for(int i=1;i<arr.length-1;i++) { 
			res[i]=arr[i-1]+arr[i+1];
		}
		res[arr.length-1]=arr[arr.length-2];
		
		System.out.println(Arrays.toString(res));
	}

}
