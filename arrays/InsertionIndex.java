package com.java.arrays;

public class InsertionIndex {

	public static void main(String[] args) {
		int arr[] = {1,2,3,5};
		int tar = 4;
		//int index =-1;
		
		
		/*if(arr.length == 1) {
			if(arr[0] == tar) {
				index =0 ;
			}else if(arr[0] < tar) {
				index = 1;
			}else {
				index = 0;
			}
		}*/
		
		
		/*
		for(int i=0; i<arr.length-1; i++) {
			if(arr[i] == tar) {
				index = i;
			}
			if(tar>arr[i] && tar < arr[i+1]) {
				index = i+1;
			}
		}*/
		int low=0;
		int high = arr.length-1;
		
		while(low<=high) {
			int mid = (low+high)/2;
			if(arr[mid] == tar) {
				System.out.println("Found at: " + mid);
				return;
				
			}else if(tar < arr[mid]) {
				high = mid -1;
			}else {
				low = mid+1;
			}
			
		}
		System.out.println("Found at : " + low);
	}
}
