package com.Arrays;

import java.util.Arrays;

public class Selection_sort {

	public static void main(String[] args) {
		int[]arr= {99,88,77,66,44,55,22,11,33};
		int temp=0;
		for(int i=0;i<arr.length-1;i++) {
			int minindex=i;
			for(int j=i+1;j<arr.length;j++) {
				if(arr[j]<arr[minindex]) {
					minindex=j;
				}
			}
			temp=arr[i];
			arr[i]=arr[minindex];
			arr[minindex]=temp;
		}
		System.out.println(Arrays.toString(arr));
		
	}

}
