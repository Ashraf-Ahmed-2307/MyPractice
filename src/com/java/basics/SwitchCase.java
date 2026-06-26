package com.java.basics;
//import java.io.IOException;
import java.util.Scanner;
public class SwitchCase {

	public static void main(String[] args) { // throws IOException
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the char value: ");
		char ch = sc.next().charAt(0);
		 
		//String str = "";
		//char ch = (char)(System.in.read());		
		
		
		/*int num = sc.nextInt();
		switch(num) {
		case 1:{
			System.out.println("This is Case one");
			break;
		}case 2:{
			System.out.println("this is case two");
			break;
		}case 3:{
			System.out.println("this is case three");
			break;
		}case 4:{ 
			System.out.println("this is case four");
			break;
		}case 5:{
			System.out.println("this is case five");
			break;
		}
		default:{
			System.out.println("This is default case");
		}
		}*/
		switch(ch) {
		case 'a':
		case 'e':
		case 'i':
		case 'o':
		case 'u':
		case 'A':
		case 'E':
		case 'I':
		case 'O':
		case 'U':{
			System.out.println("Given char is Vowel");
			break;
		}default:{
			System.out.println("Given char is Consonant");
		}
		}
		sc.close();
	}

}
