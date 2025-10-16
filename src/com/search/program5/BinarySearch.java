package com.search.program5;

public class BinarySearch {

	public static int search(int[] a, int target, int l, int h) {

		int mid = (l + h) / 2;

		if (l > h) {
			return -1;
		}

		if (a[mid] == target) {
			return mid;
			
		} else if (a[mid] < target) {

			return search(a, target, mid + 1, h);

		} else {
			return search(a, target, l, mid - 1);
		}

	}

}
