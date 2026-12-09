package com.arrays;

public class WaterStorage {
    public static void main(String[] args) {
        int[] arr = new int[] {1, 8, 6, 2, 5, 4, 8, 3, 7};
        int left = 0;
        int right = arr.length - 1;
        int maxOverAll = 0;

        while (left < right) {
            int width = right - left;
            int height = Math.min(arr[left], arr[right]);
            maxOverAll = Math.max(maxOverAll, height * width);

             if (arr[left] < arr[right]) {
                left++;
            } else {
                right--;
            }
        }
        System.out.println(maxOverAll);
    }
}
