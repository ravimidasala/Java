package com.arrays;

public class MaximumNumberSW {

	void main() {
		
		int[] arr= {1,-1,3,5,2,1,4,6}; 
		int k=3;
		int left=0,right=k-1;
		
		while(right<arr.length) {
			
			int i=left;
			int max=left;
			
			while(i<=right) {
				if(arr[i]>arr[max]) {
					max=i;
				}
				i++;
			}
			
			System.out.println(arr[max]);
			left++;
			right++;
			
		}
		
	}
	
	
}
