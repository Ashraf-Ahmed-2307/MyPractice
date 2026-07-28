package com.java.sortings;

import java.util.Arrays;

public class MergeSorting {
	
	/*public static void mergeSort(int[] arr, int noOfEle) {
		if(noOfEle<2) {
			return;
		}
		
		int mid = noOfEle/2;
		int[] leftArr = new int[mid];
		int[] rightArr = new int[noOfEle - mid];
		for(int i=0; i<mid; i++) {
			leftArr[i] = arr[i];
		}
		for(int i=mid; i<noOfEle; i++) {
			rightArr[i-mid] = arr[i];
		}
		
		mergeSort(leftArr, mid);
		mergeSort(rightArr, noOfEle-mid);
		
		merge(arr, leftArr, rightArr, mid, noOfEle-mid);
	}

	private static void merge(int[] arr, int[] leftArr, int[] rightArr, int left, int right) {
		int i=0, j=0, k=0;
		while(i<left && j<right) {
			if(leftArr[i] <= rightArr[j]) {
				arr[k++] = leftArr[i++];
			}else {
				arr[k++] = rightArr[j++];
			}
		}
		while(i<left) {
			arr[k++] = leftArr[i++];
		}
		while(j<right) {
			arr[k++] = rightArr[j++];
		}
		
	}*/
	
	public static void mergeSort(int[] arr, int noOfEle) {
		if(noOfEle < 2) {
			return ;
		}
		int mid = noOfEle/2;
		 int[] leftArr = new int[mid];
		 int[] rightArr = new int[noOfEle - mid];
		 
		 for(int i=0; i<mid; i++) {
			 leftArr[i] = arr[i];
			 
		 }
		 for(int i=mid; i<noOfEle; i++) {
			 rightArr[i-mid] = arr[i];
		 }
		 mergeSort(leftArr, mid);
		 mergeSort(rightArr, noOfEle-mid);
		 
		 merge(arr,leftArr,rightArr,mid,noOfEle-mid);
	}
	
	private static void merge(int[] arr, int[] leftArr, int[] rightArr, int left, int right) {
		
		int i=0,j=0,k=0;
		
		while(i<left && j<right) {
			if(leftArr[i] <= rightArr[j]) {
				arr[k++] = leftArr[i++];
			}else {
				arr[k++] = rightArr[j++];
			}
		}
		while(i<left) {
			arr[k++] = leftArr[i++];
		}
		while(j<right) {
			arr[k++] = rightArr[j++];
		}
		
		
	}

	public static void main(String[] args) {
		int[] arr = {3,6,9,5,4,1,2,7,8};
		int n= arr.length;
		mergeSort(arr, n);
		System.out.println(Arrays.toString(arr));
	}
}
