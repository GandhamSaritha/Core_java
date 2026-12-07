package com.Arrays;

public class Sum_of_num {

	public static void main(String[] args) {
		int[] arr= {10,20,30,40,50};
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			sum=sum+arr[i];
		}
		System.out.println("Sum of the numbers:"+sum);
	}

}
