package com.java.arrays;

public class FindNumber {

	public static void main(String[] args) {
		/*String arr[] = {"bahu", "bali", "deva", "sena"};
		String target = "deva";
		int index = -1;
		for(int i=0; i<arr.length; i++) {
			if(arr[i].equals(target)) {
				index = i;
				break;
			}
		}
		System.out.println(index != -1? "fount at: " + index : "not found");*/
		
		String s = "developer";
		char target = 'p';
		int index = -1;
		for(int i=0; i<s.length(); i++) {
			if(s.charAt(i) == target) {
				index = i;
				break;
			}
		}
		System.out.println(index != -1? "fount at: " + index : "not found");
	}

}
