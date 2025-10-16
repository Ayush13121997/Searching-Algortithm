package com.search.program2;

import java.util.ArrayList;

public class LinearSearch {

	public static ArrayList search(int[] a, int target) {

		int i , index = -1;
		
		ArrayList list = new ArrayList<>();
		
		for (i = 0; i < a.length; i++) {
			if (a[i] == target) {
				 list.add(i);
			}
		}

		return list;
	}

}
