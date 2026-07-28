package com.dsa.strings;
import java.util.*;
public class ValidPalindrome {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s = "A man, A Plan, a canal : Panama";
		String s3 = s.toLowerCase();
		String s1 ="";
		for(int i=0; i<s.length(); i++) {
			if(s3.charAt(i) == ','||s3.charAt(i) == ':' || s3.charAt(i) == ' ') {
				continue;
			}else {
				s1 +=s3.charAt(i);
			}
		}
		String s2 = "";
		for(int i=s1.length() -1 ; i>=0; i--) {
			s2 += s1.charAt(i);
		}
		
		if(s1.equals(s2)) {
			System.out.println("Valid Palindrome");
		}else {
			System.out.println("Not a palindrome");
		}
		sc.close();
		

	}

}
