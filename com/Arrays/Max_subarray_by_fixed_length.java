package com.Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Max_subarray_by_fixed_length {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int[] arr= {5,-1,5,7,9,8};
		int maxSum = 0;
		System.out.println("Enter size of SubArray:");
		int k=sc.nextInt();
		for(int i=0;i<arr.length;i++) {
			int x=i;
			int sum=0;
			for(int j=1;j<=k;j++) {
				sum = sum+arr[x];
				System.out.print(arr[x]+" ");
				x++;
				if(x==arr.length) {
					x=0;
				}
			}
			if(sum>maxSum) {
				maxSum=sum;
			}
			System.out.println();
		}
	System.out.println(maxSum);
	}

}
