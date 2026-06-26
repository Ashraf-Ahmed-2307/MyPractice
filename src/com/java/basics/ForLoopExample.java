package com.java.basics;
import java.util.*;

public class ForLoopExample {

	public static void main(String[] args) {
		Scanner sc  = new Scanner(System.in);
		int n = sc.nextInt();
		int rev = 0 , temp;
		for(; n!= 0 ;) {
			temp=n%10;
			rev = rev*10 + temp;
			n=n/10;
		}
		
		/*for(int i=1; i<n; i++) {
			pro = pro * i;
		}*/
		System.out.println("The rev  value is: " + rev);
		sc.close();
	}

}
