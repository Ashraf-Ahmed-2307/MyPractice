package com.java.arrays;

public class ContainerWithMaxWater {

	public static void main(String[] args) {
		int arr[] = {1,8,6,2,5,4,8,3,7};
		int left = 0;
		int right = arr.length-1;
		int max = 0;
		while(left<right) {
			int width = right-left;
			int height = Math.min(arr[left], arr[right]);
			int area = height * width;
			max = Math.max(max, area);
			if(arr[left] < arr[right]) {
				left++;
			}
			else {
				right--;
			}
			
		}
		System.out.println("The maximum container area is: "+max);

	}

}
