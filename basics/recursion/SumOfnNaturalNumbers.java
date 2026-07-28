package com.java.basics.recursion;

public class SumOfnNaturalNumbers {
	
	public static int sum1(int n) {
		if(n==0) {
			return 0;
		}		
		return n%10 + sum1(n/10);
	}

	public static void main(String[] args) {
		int s = sum1(559);
		System.out.println(s);
	}
	
}
