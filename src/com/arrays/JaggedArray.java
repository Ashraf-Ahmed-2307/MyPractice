package com.arrays;
import java.util.*;

public class JaggedArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[][] arr = new int[4][];
		
		arr[0] = new int[3];
		arr[1] = new int[5];
		arr[2] = new int[2];
		arr[3] = new int[4];
		System.out.println("Enter Values: ");
		for(int i=0; i<arr.length;i++) {
			for(int j = 0; j<arr[i].length;j++) {
				arr[i][j] = sc.nextInt();
			}
		}
		System.out.println("Output: ");
		for(int i=0; i<arr.length;i++) {
			for(int j = 0; j<arr[i].length;j++) {
				System.out.print(    arr[i][j]+ " "); 
			}
			System.out.println();
		}
		sc.close();

	}

}
