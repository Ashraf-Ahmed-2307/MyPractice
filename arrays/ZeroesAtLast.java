package com.java.arrays;

import java.util.Arrays;

public class ZeroesAtLast {

	public static void main(String[] args) {
		int[] arr = {0,1,3,4 ,0,5};
		int slow = 0;
		int fast = 0;
		
		while(fast<=arr.length-1) {
			if(arr[fast] != 0) {
				int temp = arr[slow];
				arr[slow] = arr[fast];
				arr[fast] = temp;
				slow++;
			}
			fast++;
		}
		System.out.println(Arrays.toString(arr));

	}

}
