package com.java.arrays;

public class FirstLastOccurence {

	public static void main(String[] args) {
		int first = -1;
		int last = -1;
		
		int arr[] = {1,2,2,3,3,3,4,4,4,4,5,5,5,7};
		for(int i=0; i<arr.length; i++) {
			if(arr[i] == 4) {
				first = i;
				break;
			}
		}
		for(int i=0; i<arr.length; i++) {
			if(arr[i] == 4) {
				last = i;
			}
		}
		
		/*for(int i=arr.length-1; i>=0; i--) {
			if(arr[i] == 4) {
				last = i;
				break;
			}
		}*/
		System.out.println("First Index: " + first + ", Last Index: " + last);
	}
}
