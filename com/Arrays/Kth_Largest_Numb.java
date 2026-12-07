package com.Arrays;

import java.util.Scanner;

public class Kth_Largest_Numb {

	public static void main(String[] args) {
		int[] arr= {10,20,4,89,44,29,12,5};
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter K element:");
		int k=sc.nextInt();
		int result = findk(arr,k);
		System.out.println(result);
	}
//sort the array in descending order using Bubble Sort
	static int findk(int[]a,int k) {
		for(int i=0;i<a.length-1;i++){
			for(int j=0;j<a.length-i-1;j++) {
// Swap if the current element is smaller than the next element
				if(a[j]<a[j+1]) {
					int temp=a[j];
					 a[j]=a[j+1];
					 a[j+1]=temp;
				}
			}
			
		}
// After descending sort, array becomes: {89,44,29,20,12,10,5,4}
	return a[k-1];	
	}

}
