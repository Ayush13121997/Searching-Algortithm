package com.search.program2;

import java.util.Arrays;
import java.util.Scanner;

public class LinearSearchRunner {

	public static void main(String[] args) {
		
		int[] a = {10, 11, 12, 13, 11, 12, 11, 8, 19, 11};
		
		System.out.println("Array => "+Arrays.toString(a));
		
		try (Scanner sc = new Scanner(System.in)) {
			
			System.out.println("Enter Key element to search : ");
			
			int target = sc.nextInt();
			
			System.out.println(LinearSearch.search(a, target));

		}
		
	}

}
