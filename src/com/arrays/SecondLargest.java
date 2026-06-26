package com.arrays;

import java.util.Scanner;

public class SecondLargest {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size: ");
		int n = sc.nextInt();
		
		int[] arr = new int[n];
		System.out.println("Enter array values: ");
		for(int i=0; i<arr.length ; i++) {
			arr[i] = sc.nextInt();
		}
		int lar = Integer.MIN_VALUE;
		int seclar = Integer.MIN_VALUE;
		
		for(int i=0; i<arr.length; i++) {
			if(arr[i] > lar) {
				seclar = lar;
				lar = arr[i];
			}
			else if(arr[i] > seclar && arr[i]!=lar) {
				seclar = arr[i];
			}
		}
		System.out.println("second largest: "+ seclar);
		sc.close();
	}

}
