package com.java.sortings;

import java.util.Arrays;

public class BubbleSorting {

	public static void main(String[] args) {
		int[] arr = {6,1,3,9,11,4};
		int n = arr.length;
		for(int i=0; i<n-1; i++ ) {
			
			boolean swapped = false;
			
			for(int j=0; j<n-i-1; j++) {
				if(arr[j]>arr[j+1]) {
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
					swapped = true;
				}
			}
			if(!swapped) {
				break;
			}
		}
		System.out.println(Arrays.toString(arr));
	}
}
