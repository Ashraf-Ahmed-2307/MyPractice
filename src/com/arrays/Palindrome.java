package com.arrays;
import java.util.*;
public class Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=  new Scanner(System.in);
		String s = sc.nextLine();
		char[]  ch = s.toCharArray();
		
		char[] rev = new char[ch.length];
		
		
		int j=0;
		for(int i=ch.length-1; i>=0; i--) {
			rev[j] = ch[i];
			j++;
		}
		
		
		boolean res = true;
		
		
		for(int i = 0; i<ch.length; i++) {
			if(ch[i] != rev[i]) {
				res = false ;
				break;
			}
			
		}
		System.out.println(res);
		sc.close();

	}

}
