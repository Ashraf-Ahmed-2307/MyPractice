package com.arrays;
import java.util.*;

public class TwoDimensionalArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter row size:");
		int r = sc.nextInt();
		
		System.out.println("Enter col size: ");
		int c = sc.nextInt();
		
		System.out.println("Enter values: ");
		int[][] arr = new int[r][c];
		
		
		for(int i=0; i<r; i++) {
			for(int j=0; j<c; j++) {
				arr[i][j] = sc.nextInt();
			}
		}
		
		
		System.out.println("Output: ");
		for(int i=0; i<r; i++) {
			for(int j=0; j<c; j++) {
				System.out.print(arr[i][j]+ " ");;
			}
			System.out.println();
		}
		
		sc.close();
	}

}
