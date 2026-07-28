package com.java.arrays;

import java.util.Arrays;

public class MergeSortedArrays {

	public static void main(String[] args) {
		int arr[] = {1,3,5}; 
		int arr1[] = {2,4,6};
		int l =arr.length+arr1.length;
		int mer[] = new int[l];
		int m = 0;
		int i=0;
		int j=0;
		while(i<arr.length && j<arr1.length) {
			if(arr[i] < arr1[j]) {
				mer[m++] = arr[i++];
			}else {
				mer[m++] = arr1[j++];
			}
			
		}
		while(i<arr.length) {
			mer[m++] = arr[i++];
		}
		while(j<arr1.length) {
			mer[m++] = arr1[j++];
		}
		System.out.println(Arrays.toString(mer));

	}

}
