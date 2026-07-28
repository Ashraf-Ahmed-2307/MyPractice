package com.java.sortings;

import java.util.Arrays;

public class SelectionSorting {

	public static void main(String[] args) {
		int[] arr = {6,4,3,1,8,5,8,9};
		int n = arr.length;
		for(int i=0; i<n-1; i++) {
			
			int min = i;
			
			for(int j=i+1; j<n; j++) {
				if(arr[j] < arr[min]) {
					min = j;
				}
			}
			int temp = arr[i];
			arr[i] =arr[min];
			arr[min]= temp;
		}
		System.out.println("Ascending Order: "+Arrays.toString(arr));
		
		System.out.println();
		for(int i=0; i<n-1; i++) {
			
			int max = i;
			
			for(int j=i+1; j<n; j++) {
				if(arr[j] > arr[max]) {
					max = j;
				}
			}
			int temp = arr[i];
			arr[i] =arr[max];
			arr[max]= temp;
		}
		System.out.println("Descending order: "+Arrays.toString(arr));
	}

}
