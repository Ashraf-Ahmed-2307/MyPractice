package com.java.arrays;

public class MaxSubArraySum {

	public static void main(String[] args) {
		int arr[] = {1,3,5,6,1,2,4};
		int k= 3;
		int max = 0;
		int winsum=0;
		if(arr.length<k) {
			return;
		}else {
		for(int i=0; i<k;i++) {
			winsum=winsum+arr[i];
		}
		max=winsum;
		for(int i=k; i<arr.length;i++) {
			winsum = winsum+arr[i]-arr[i-k];
			max = Math.max(max,winsum);
		}
		System.out.println(max);
		}

	}

}
