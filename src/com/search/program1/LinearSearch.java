package com.search.program1;

public class LinearSearch {

	public static int search(int[] a, int target) {

		int i , index = -1;

		for (i = 0; i < a.length; i++) {
			if (a[i] == target) {
				index = i;
				break;
			}
		}

		return index;
	}

}
