package com.arrays;

import java.util.Arrays;

public class RangeCheck {
    public static void main(String[] args) {
        int[][] arr = { { 1, 6 }, { 2, 5 }, { 0, 2 }, { 4, 5 } };

         Arrays.sort(arr, (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(b[1], a[1]));

        int maxEnd = Integer.MIN_VALUE;
        for (int[] range : arr) {
             int isCovered = (range[1] <= maxEnd) ? 1 : 0;
            System.out.println(range[0] + "," + range[1] + " => " + isCovered);
            maxEnd = Math.max(maxEnd, range[1]);
        }
    }
}
