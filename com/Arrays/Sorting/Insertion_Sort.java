package com.Arrays.Sorting;

import java.util.Arrays;

public class Insertion_Sort {

	public static void main(String[] args) {
		int[] arr= {1,22,33,44,66,55,88,99,77};
		for(int i=0;i<arr.length;i++) {
			int temp=arr[i];
			int j=i;
			while(j>0 && arr[j-1]>temp) {
				arr[j]=arr[j-1];
				j=j-1;
			}
			arr[j]=temp;
		}
		System.out.println(Arrays.toString(arr));
	}

}
