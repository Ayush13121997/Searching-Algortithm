package com.search.program4;

public class BinarySearch {

	public static int search(int[] a, int target) {

		int l = 0 , h = a.length-1 , mid ;
		
		while(l <= h) {
			
			mid = (l+h)/2;
			
			if(a[mid] == target) {
				return mid ;
			}
			else if(a[mid] < target) {
				
				 l = mid + 1;
				
			}else if(a[mid] > target) {
				h = mid - 1;
			}
			
			
		}
		
		
		return -1;
		
	}

}
