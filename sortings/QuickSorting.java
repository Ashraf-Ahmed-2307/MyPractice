package com.java.sortings;

public class QuickSorting {
	public static void quickSort(int[] arr, int n) {
		if(n<=1) {
			return ;
		}
		int pivot = n-1; 
		
		sorting(arr,pivot);
		
		int leftArr[] = new int[pivot];
		int rightArr[] = new int[n-pivot];
		
		//quickSort()
		
	}
	private static void sorting(int[] arr, int pivot) {
		
		
	}
	public static void main(String[] args) {
		int[] arr = {3,6,9,5,4,1,2,7,8};
		//int n= arr.length;

	}

}
