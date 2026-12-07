package com.Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Sum_prev_next {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number of elements:");
		int size=sc.nextInt();
		int[] arr=new int[size];
		System.out.println("enter elements:");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println(Arrays.toString(arr));
		for(int i=0;i<arr.length;i++) {
			int sum=0;
			if(i==0) {
				sum=arr[i]+arr[i+1];
			}else if(i==arr.length-1) {
				sum=arr[i]+arr[i-1];
			}else {
				sum=arr[i-1]+arr[i+1];
			}
			System.out.println(sum);
		}
		
	}

}
