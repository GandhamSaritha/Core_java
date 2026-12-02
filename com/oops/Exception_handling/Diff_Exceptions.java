package com.oops.Exception_handling;

import java.util.Scanner;

public class Diff_Exceptions {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		try {
		System.out.println("Enter a number:");
		int a=sc.nextInt();
		System.out.println("Enter a number:");
		int b=sc.nextInt();
		System.out.println(a/b);
		}catch(Exception e){
			System.out.println(e.getMessage());
			System.out.println(e.toString());
			e.printStackTrace();
		}finally {
			System.out.println("in finally");
		}
	}

}
