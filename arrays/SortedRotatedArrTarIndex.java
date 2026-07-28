package com.java.arrays;

public class SortedRotatedArrTarIndex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {4,5,6,7,0,1,2};
		int tar = 0;
		
		int low = 0;
		int high = arr.length-1;
		while(low<=high) {
			int mid = (low+high)/2;
			if(arr[mid] == tar) {
				System.out.println(mid);
				
			}
			/*if(tar < arr[mid]) {
				if(arr[low]<=arr[mid]) {
					high = mid -1;
				}
			}else {
				if(arr[mid] <= arr[high]) {
					low = mid +1;
				}
			}*/
			if (arr[low] <= arr[mid]) {

                if (tar >= arr[low] && tar < arr[mid]) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }

            }
            else {

                if (tar > arr[mid] && tar <= arr[high]) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }

            }
		}	

	}

}
