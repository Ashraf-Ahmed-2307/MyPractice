package com.java.basics;
import java.util.*;

public class NeonNumber {

	public static void main(String[] args) {
		Scanner sc  = new Scanner(System.in);
		int n = sc.nextInt();
		int d = n*n;
		int sum = 0;
		while(d>0) {
			int temp = d%10;
			sum += temp;
			d/=10;
			
		}
		if(n == sum) {
			System.out.println("Neon Number.");
		}else {
			System.out.println("Not Neon Number.");
		}
		
		sc.close();

	}

}
