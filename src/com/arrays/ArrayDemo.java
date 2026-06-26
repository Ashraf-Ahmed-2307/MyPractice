package com.arrays;
import java.util.*;
public class ArrayDemo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
	
		System.out.println("Enter array size: ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		
		
		System.out.println("Enter array values: ");
		for(int i=0; i<arr.length ; i++) {
			arr[i] = sc.nextInt();
		}
		
		
		System.out.print("Given order: ");
		for(int i=0; i<arr.length; i++) {
			System.out.print(arr[i]+ " ");
		}
		System.out.println();
		
		
		System.out.println("Reverse order: ");
		for(int i=arr.length -1 ; i>= 0; i--) {
			System.out.print( arr[i]+ " ");
		}
		System.out.println();
		
		int sum = 0;
		for(int j : arr) {
			sum+=j;
		}
		
		double avg = sum/n;
		System.out.println("Sum of arr is: "+ sum);

		System.out.println("Average of nums: "+avg);
		
		
		int min  = Integer.MAX_VALUE;
		for(int i : arr) {
			if(i < min) {
				min = i;
			}
		}
		System.out.println("The mininum value: "+ min);
		
		int max = Integer.MIN_VALUE;
		for(int i: arr) {
			if(i > max) {
				max = i;
			}
		}
		System.out.println("The maximum value: "+max);
		
		int tar = 5;
		for(int i=0; i<arr.length; i++) {
			if(arr[i] == tar) {
				System.out.println("The index of target: "+ i);
				break;
			}
		}
		sc.close();
	}

}
