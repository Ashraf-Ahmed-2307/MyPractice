package com.java.basics;

public class Pattern2WhileLoop {

	public static void main(String[] args) {
		/*int n=9;
		 for(int i=1;i<=n;i++) {
			 int k;
			 for( k=1;k<i;k++) {
				 System.out.print(" ");
			 }
			 for(int j=1;j<=(n-(i*2));j++) {
				 System.out.print(j+" ");
			 }
			 System.out.println();
		 }*/
		int n = 7;
        int spaces = 0;

        for (int i = n; i >= 1; i -= 2) {

            // Print leading spaces
            for (int s = 0; s < spaces; s++) {
                System.out.print(" ");
            }

            // Print numbers
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }

            System.out.println();

            spaces += 2;
        }

	}

}
/*
  int n=5;
		 for(int i=n;i>=1;i--) {
			 int k;
			 for( k=n;k>i;k--) {
				 System.out.print(" ");
			 }
			 for(int j=1;j<=i;j++) {
				 System.out.print(j+" ");
			 }
			 System.out.println();
		 }
*/