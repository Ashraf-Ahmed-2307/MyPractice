package com.java.arrays;
import java.util.*;

//Update the array at the given index , 
//such that index not be negative and less than length of array

public class Array1 {



	public static void updateElement(int arr[], int size, int pos, int newValue) {
		if(pos<0 || pos > size) {
			System.out.println("Invalid Position");
		}else {
			arr[pos] = newValue;
			System.out.println("Updated array: " + pos + " " + newValue);
		}
	}
	
	
	
	public static void zerosAtLast(int[] arr1, int[] arr2) {
		
		int j = 0;
		
		for(int i=0; i<arr1.length; i++) {
			
			if(arr1[i] != 0) {
				arr2[j] = arr1[i];
				j++;
			}
		}
	}
	
	
	
	public static void zerosAtBegining(int[] arr1, int[] arr2) {
		int c = 0;
		
		for(int i=0; i<arr1.length; i++) {
			if(arr1[i] == 0) {
				c += 1;
			}
		}
		
		for(int i=0; i<=c; i++) {
			arr2[i] = 0;
		}
		
		for(int i=0; i<arr1.length; i++) {
			if(arr1[i]!=0) {
				arr2[c] = arr1[i];
				c+=1;
			}
		}	
	}
	
	
	

	public static void main(String[] args) {
		
		/*int[] arr = {8,5,9,7,5,4};
		System.out.println("Old array: " + Arrays.toString(arr));
		Array1.updateElement(arr, arr.length, 4, 7);
		System.out.println("New array: " + Arrays.toString(arr));*/
		
		/*int[] arr1 = {1, 0, 3, 0, 5};
		System.out.println("Old array: " + Arrays.toString(arr1));
		int[] arr2 = new int[arr1.length];
		Array1.zerosAtLast(arr1, arr2);
		System.out.println("New array: " + Arrays.toString(arr2));*/
		
		int[] arr1 = {1, 0, 3, 0, 5};
		System.out.println("Old array: " + Arrays.toString(arr1));
		int[] arr2 = new int[arr1.length];
		Array1.zerosAtBegining(arr1, arr2);
		System.out.println("New array: " + Arrays.toString(arr2));
	}

}
