package com.java.basics;
import java.util.*;
public class PatternWhileLoop {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int space = 0;
		
		while(n>0) {
			int s=0;
			while(s<space) {
				System.out.print(" ");
				s++;
			}
			int j = 1;
			while(j<=n) {
				System.out.print(j);
				j++;
			}
			System.out.println();
			space++;
			n--;
			
		/*
		  int n=5;
		 for(int i=n;i>=1;i--) {
			 int k;
			 for( k=n;k>i;k--) {
				 System.out.print(" ");
				 
			 }
			 for(int j=1;j<=i;j++) {
				 System.out.print("j");
			 }
			 System.out.println();
		 }
		 */
			
		}
		sc.close();

	}

}
