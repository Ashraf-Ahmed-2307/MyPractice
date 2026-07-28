package com.java.arrays;

//import java.util.Arrays;
import java.util.Scanner;

//insert a element at position and the insertion should be done not update
public class ArrayDemo {
	
	//this method is to delete the element at the position
	public static void deleteElement(int arr[], int len1, int ar[], int pos) {
		for(int i=0; i<len1-1; i++) {
			if(i<pos) {
				ar[i] =arr[i];
			}
			else {
				ar[i] = arr[i+1];
			}
		}
	}
	
	//this 
	public static void insertElement(int arr[], int len1, int ar[], int pos, int ele) {
		for(int i=0; i<len1+1; i++) {
					
			if(i<pos){
				ar[i] = arr[i];
			}
			
			else if(i == pos) {
				ar[i] = ele;
			}
			
			else {
				ar[i] = arr[i-1];
			}
		}
	}
	
	
	public static void majorityCount(int[] arr3) {
		int n = arr3.length/2;
		int c = 0;
		for(int i=0; i<arr3.length;i++) {
			int e = arr3[i];
			c=0;
			for(int k = 0; k<arr3.length; k++) {
				if(arr3[k] == e) {
					c+=1;
				}
			}
			if(c >= n) {
				System.out.println("The element is: " + e);
				return;
			}
			
		}
		System.out.println("No majority element");
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		/*int[] arr = {1,8,3,9,2,47};
		System.out.println("Old array: " + Arrays.toString(arr));
		int[] ar = new int[arr.length-1];
		ArrayDemo.deleteElement(arr, arr.length, ar, 2);
		System.out.println("New Array: " + Arrays.toString(ar));*/
		
		/*int[] arr1 = {1,8,85,5,47};
		System.out.println("Old array: " + Arrays.toString(arr1));
		int ar[] = new int[arr1.length+1];
		ArrayDemo.insertElement(arr1, arr1.length, ar, 3, 99);
		System.out.println("New array: " + Arrays.toString(ar));*/
		
		int[] arr3 = {1,1,3,5,6,6,7,7,7};
		ArrayDemo.majorityCount(arr3);
		
		
		sc.close();
	}

}
