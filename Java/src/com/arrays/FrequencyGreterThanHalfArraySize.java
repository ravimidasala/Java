package com.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.Map;

public class FrequencyGreterThanHalfArraySize {

	public static void main(String[] args) {
	 
		ArrayList<Integer> arr1 = new ArrayList<>(Arrays.asList(1, 1, 1, 0, 0, 1, 0));

		Map<Integer, Integer> freq = new Hashtable<>();

		for (Integer element : arr1) {

			freq.put(element, freq.getOrDefault(element, 0) + 1);
		}
		System.out.println(freq);
		for (Integer element : freq.keySet()) {
			if (freq.get(element) > arr1.size() / 2)
				System.out.println(element);
		}
		 
//		freqThanHalf();

	}
	
	private static void freqThanHalf() {
		int[] a= {1, 1, 1, 0, 0, 1, 0};
		
		boolean[] visited=new boolean[a.length];
		
		for(int i=0;i<a.length;i++) {
			if(visited[i])continue;
			int count=1;
			for(int j=i+1;j<a.length;j++) {
				
				if(a[i]==a[j]) {
					count++;
					visited[j]=true;
				}
			}
			
			if(count>a.length/2)System.out.println(a[i]);
			
		}
		
	}

}
