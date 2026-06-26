package com.java.basics;

import java.util.Scanner;

public class IfExample {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n1 = sc.nextInt();
		int n2 = sc.nextInt();
		if(n1>n2) {
			System.out.println("N1 is Greater number");
		}else {
			System.out.println("N2 is greater number");
		}
		
		sc.close();
	}

}
