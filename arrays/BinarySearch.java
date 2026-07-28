package com.java.arrays;
import java.util.Scanner;
public class BinarySearch {
	
	public  static int binary(int left, int right, int[] arr, int target) {
		int mid = left+(right-left)/2;
		if(left>right) {
			return -1;
		}
		if(arr[mid] == target) {
			return mid;
		}
		else if(arr[mid] < target) {
			return binary(mid+1,right,arr,target);
		}
		
		return binary(left,mid-1,arr,target);
		
		
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] arr = {12,17,25,36,45,57,61,73,84,98};
		int left = 0;
		int right = arr.length-1;
		System.out.println("Enter Target Value: ");
		int target = sc.nextInt();
		int res = BinarySearch.binary(left,right,arr,target);
		System.out.println(res);
		
		sc.close();
	}

}
