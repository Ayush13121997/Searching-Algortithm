package com.search.program5;

import java.util.Arrays;
import java.util.Scanner;

public class BinarySearchRunner {

	public static void main(String[] args) {
		
		int[] a = {10, 34, 23, 22, 56, 65, 77, 78, 87, 99};
		
		Arrays.sort(a);
		
		System.out.println("Array => "+Arrays.toString(a));
		
		try (Scanner sc = new Scanner(System.in)) {
			
			System.out.println("Enter Key element to search : ");
			
			int target = sc.nextInt();
			
			System.out.println(BinarySearch.search(a, target, 0 , a.length-1));

		}
		
	}

}
