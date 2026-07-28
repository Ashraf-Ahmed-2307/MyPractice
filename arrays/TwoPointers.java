package com.java.arrays;

//import java.util.Collections;

//import java.util.*;

public class TwoPointers {

	public static void main(String[] args) {
		int[] arr = {1,2,4,5,6,8,10};
		int target = 10;
		int left = 0;
		int right = arr.length-1;
		while(left<right) {
			if((arr[left] + arr[right]) == target) {
				System.out.println("Pair Found: "+arr[left]+ " " + arr[right]);
				left++;
				right--;
			}
			else if((arr[left] + arr[right]) > target) {
				right--;
			}else if((arr[left] + arr[right]) < target) {
				left++;
			}
		}
		// Palindrome of a String.
		String s = "level";
		left=0;
		right = s.length()-1;
		boolean b = true;
		while(left<right) {
			if(s.charAt(left) != s.charAt(right)) {
				b=false;
				break;
			}else {
				b=true;
			}
			left++;
			right--;
		}
		System.out.println(b?"Palindrome":"Not Palindrome");
		
		//Reverse a String
		String str = "Ashraf";
		left = 0;
		right = str.length()-1;
		
		/*String s1  = "";
		while(right>=0) {
			s1 = s1 + str.charAt(right);
			right--;
		}
		System.out.println(s1);*/
		

	}

}
