package com.Arrays.searching;

import java.util.Scanner;

public class Linear_search {

	public static void main(String[] args) {
		int[] arr= {99,11,88,22,77,33,66,44,55};
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter searching key value:");
		int key=sc.nextInt();
		boolean status=false;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==key) {
				System.out.println("Element will be found at index:"+i);
				status=true;
				break;
			}
		}
		if(!status) {
			System.out.println("Element is not found !!");
		}
	}

}
