package com.arrays;
import java.util.*;

public class Prime {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size: ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter numbers: ");
		for(int i=0; i<arr.length; i++) {
			arr[i] = sc.nextInt();
			
		}
		System.out.print("The prime numbers are: ");
		for(int i=0; i<n; i++) {
			int count = 0;
			for(int j=1; j<=arr[i]; j++) {
				if(arr[i] % j == 0) {
					count+=1;
				}
				
				
			}
			if(count==2) {
				System.out.print(arr[i]+" ");
			}
			
		}
		sc.close();
		
	}

}
