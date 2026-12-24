package com.arrays;

public class EquilibriumIndex {

	public static void main(String[] args) {

		int[] nums = { 1, 3, 5, 2, 2 };

		int i = 0;
		int leftSum = 0, rightSum = 0;
		int j = nums.length - 1;

		while (j > i) {

			leftSum += nums[i];
			rightSum += nums[j];

			if (leftSum - rightSum == 0) {
				System.out.println(i + 1);
				break;
			}

			i++;
			j--;

		}

	}

}
