package com.search.program3;

import java.util.ArrayList;

public class LinearSearch {

	public static ArrayList search(int[] a, int target) {

		int i , c = 0;
		
		ArrayList list = new ArrayList<>();
		
		for (i = 0; i < a.length; i++) {
			if (a[i] == target) {
				c++;
				
				list.add(i);
				
				if(c > 2) {
					break;
				}
			}
		}

		return list;
	}

}
