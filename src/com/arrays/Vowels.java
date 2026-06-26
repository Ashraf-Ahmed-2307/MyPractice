package com.arrays;
import java.util.*;
public class Vowels {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter arr size: ");
		int n = sc.nextInt();
		System.out.println("Enter chars: ");
		char[] arr = new char[n];
		for(int i=0; i<arr.length; i++) {
			arr[i] = sc.next().charAt(0);
			
		}
		System.out.print("The vowels are: ");
		for(int i=0; i<arr.length; i++) {
			switch(arr[i]) {
			case 'a':
			case 'e':
			case 'i':
			case 'o':
			case 'u':
			case 'A':
			case 'E':
			case 'I':
			case 'O':
			case 'U':{
				System.out.print(arr[i] + " ");
			}
		
			}
		}
		sc.close();
	}

}
