package com.Arrays;

import java.util.Arrays;

public class Reverse_order {

	public static void main(String[] args) {
		int[] arr= {11,99,22,88,33,77,44,66,55};
		reverseArray(arr);
		System.out.println("reverse order of given array:"+ Arrays.toString(arr));
	}

	 static void reverseArray(int[] arr) {
		 int left = 0;
		 int right = arr.length-1;
		 while(left<right) {
			 int temp=arr[left];
			 arr[left]=arr[right];
			 arr[right]=temp;
			 right--;
			 left++;
		 }
	}

}
