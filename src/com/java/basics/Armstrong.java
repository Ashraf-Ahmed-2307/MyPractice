package com.java.basics;
import java.util.*;

public class Armstrong {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		while(n<10000) {
			int temp = n;
			int dig = 0;
			while(temp!=0) {
				dig++;
				temp/=10;
			}
			temp = n;
			int sum = 0;
			while(temp>0) {
				int d = temp%10;
				sum+=(int)Math.pow(d,dig);
				temp/=10;
			}
			if(sum != n) {
				n++;
				continue;
			}
			System.out.println(n + " ");
			n++;
		}
		sc.close();
	}

}
