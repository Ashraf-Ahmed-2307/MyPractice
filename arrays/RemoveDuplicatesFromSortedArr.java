package com.java.arrays;

import java.util.Arrays;

public class RemoveDuplicatesFromSortedArr {

	public static void main(String[] args) {
		int[] arr = {1,1,1,2,2,3,3,4,4,4,5,5,5,6,6,6,6,6,7,7,7,7,7};
		int slow = 0;
		int fast = 1;
		while(fast<arr.length) {
			if(arr[slow] != arr[fast]) {
				slow +=1;
				int temp = arr[slow];
				arr[slow] = arr[fast];
				arr[fast] = temp;
				fast++;
			}else if(arr[slow] == arr[fast]) {
				fast++;
			}
			
		}
		for(int i=0; i<=slow; i++) {
			System.out.print(arr[i]+" ");
		}
		System.out.println();
		//System.out.println(Arrays.toString(arr));
		int s = slow+1;
		
		System.out.println(Arrays.toString(Arrays.copyOf(arr, s)));
	}

}
