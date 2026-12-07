package com.Arrays.searching;

import java.util.Scanner;

public class Binary_Search {

	public static void main(String[] args) {
		int[] arr = {11, 22, 33, 44, 55, 66, 77, 88, 99};
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Searching element:");
		int key = sc.nextInt();
		int result = binarysearch(arr, key);
		System.out.println("Element found at index:" + result);
	}

	static int binarysearch(int[] arr, int k) {
		int low = 0;
		int high = arr.length - 1;
		while (low <= high) {
			int mid = low + (high - low) / 2;
			if (arr[mid] == k) {
				return mid;
			} else if (k < arr[mid]) {
				high = mid - 1;
			} else {
				low = mid + 1;
			}
		}
		return -1;
	}

}