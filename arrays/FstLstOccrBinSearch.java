package com.java.arrays;

public class FstLstOccrBinSearch {
	
	public static int[] calling(int arr[],int target) {
		
		int first = function(arr,target,true);
		int last = function(arr,target,false);
		
		return new int[] {first,last};
	}
	public static int function(int[] arr , int target, boolean b) {
		int low = 0;
		int high = arr.length-1;
		int first = -1;
		int last = -1;
		while(low<=high) {
			int mid = (low+high)/2;
			if(arr[mid] == target) {
				
				if(b) {
					first = mid;
					high = mid -1;
				}else {
					last = mid;
					low = mid + 1;
				}
				
			}else if(arr[mid] >target ) {
				high = mid-1;
			}else {
				low = mid+1;
			}
		}
		return b?first:last;
		
	}
	
	
	public static void main(String[] args) {
		int[] arr = {1,1,2,2,2,2,4,4,4,4,5,5,6,6,7,7,8,9};
		int target = 2;
		System.out.println("The first Index is: "+function(arr,target,true));
		System.out.println("The Last Index is: "+function(arr,target,false));
		int[] res = calling(arr,target);
		System.out.println("The first Index is: " + res[0]);
		System.out.println("The last index is: " + res[1]);
		
		
		
		
		
		
		
		
		/*int low = 0;
		int high = arr.length;
		int target = 4;
		int first = -1;
		int last = -1;
		boolean  b1 = true;
		while(low<=high) {
			int mid = (low+high)/2;
			if(arr[mid] == target) {
				
				if(b1) {
					first = mid;
					high = mid -1;
				}else {
					last = mid;
					low = mid + 1;
				}
				
			}else if(arr[mid] >target ) {
				high = mid-1;
			}else {
				low = mid+1;
			}
		}
		if(b1) {
			System.out.println("First Index: "+first);
		}else {
			System.out.println("Last Index: "+last);
		}*/
	}

}
