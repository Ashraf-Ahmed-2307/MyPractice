package com.dsa.strings;

public class FirstNonRepeatiingChar {

	public static void main(String[] args) {
		String str = "Swiss";
        int[] freq = new int[26];

        for (char c : str.toCharArray()) {
            freq[c - 'a']++;
        }

        for (char c : str.toCharArray()) {
            if (freq[c - 'a'] == 1) {
                System.out.println("character is :" + c);
                break;
            }
        }

	}

}
