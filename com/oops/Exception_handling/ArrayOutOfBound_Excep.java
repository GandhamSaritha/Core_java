package com.oops.Exception_handling;

import java.util.Scanner;

public class ArrayOutOfBound_Excep {

	public static void main(String[] args) {
		int[] arr= {10,20,30,40,50};
		Scanner sc=new Scanner(System.in);
		try {
				System.out.println("Enter index number:");
				int index=sc.nextInt();
				System.out.println(arr[index]);			
		}catch(ArrayIndexOutOfBoundsException e){
			System.out.println(e.getMessage());
		}catch(Exception e) {
			System.out.println(e.getMessage());
			System.out.println(e.toString());
		}finally {
			System.out.println("in finally!!");
		}
	}

}
