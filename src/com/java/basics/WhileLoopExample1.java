package com.java.basics;
//import java.util.*;

public class WhileLoopExample1 {
    
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i=10;
		int j = 20;
		while(i<=j) {
			if(i%2==1) {
				i++;
				continue;
			}
			System.out.println(i + " ");
			i++;
		}
		//sc.close();
		
	}

}
