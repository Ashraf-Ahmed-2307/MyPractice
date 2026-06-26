package com.java.basics;
import java.util.*;

public class Example {
	
	Example(){
		System.out.println("This is constructor");
	}
	
	
	
	
	
	void add(int a , int b) {
		System.out.println(a+b);
	}
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		//String  str = scan.nextLine();
		//int sal = scan.nextInt();
		
		//System.out.println("The given name is: " + str);
		//System.out.println("The salary is: "+ sal);
		
		Example e1 = new Example();
		e1.add(10,25);
		
		scan.close();
	}
	
}


