package com.java.sortings;

import java.util.Arrays;

public class InsertionSorting {

	public static void main(String[] args) {
		int[] arr = {6,4,5,1,3,8,7};
		int n = arr.length;
		
		for(int i=0; i<n-1; i++) {
			
			int pic = i+1;
			
			for(int j=pic; j>=1; j--) {
				if(arr[j] < arr[j-1] ) {
					int temp = arr[j];
					arr[j] = arr[j-1];
					arr[j-1] = temp;
				}
			}
			pic+=1;
		}
		System.out.println(Arrays.toString(arr));
	}
}


/*
int n= arr.length;
for(int i=1; i<n;i++) {
	int key = arr[i];
	int j=j-1;
	while(j>=0&& arr[j]>key) {
		arr[j+1]= arr[j];
		j=j-1;
	}
	arr[j+1] = key;
}
*/
