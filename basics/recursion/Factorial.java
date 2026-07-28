package com.java.basics.recursion;

public class Factorial {
	
	public static int fact(int n) {
		if(n==0 || n==1) {
			return 1;
		}
		return n*fact(n-1);
	}

	public static void main(String[] args) {
		int f = fact(1);
		System.out.println(f);
	}
}
