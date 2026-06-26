package com.java.basics;
import java.util.*;
public class PrimeNmbersInRange {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int start = sc.nextInt();
		int end = sc.nextInt();
		int count;
		/*for(;start<end;) {
			count = 0;
			for(int i=2; i<=start/2; i++) {
				if(start%i == 0) {
					count++;
				}
			}if(count == 0) {
				System.out.println("Prime No "+ start);
			}
			start++ ;
		
		}*/
		
		
		while(start <= end) {
			count = 0;
			for(int i=1; i<=start;i++) {
				if(start%i == 0) {
					count++;
				}
				
			}if(count == 2) {
				System.out.println("Prime Number is : "+ start);
			}
			start++;
		}
		sc.close();
	}
	

}
