package com.oops.Exception_handling;

import java.util.Scanner;

public class Arthimetic_Exp {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		try {
		System.out.println("Enter first number:");
		int a=sc.nextInt();
		System.out.println("Enter second number:");
		int b=sc.nextInt();
		System.out.println("---->"+a/b);
		}catch(ArithmeticException e) {
			System.out.println(e.getMessage());
		}catch(Exception e) {
			System.out.println(e.toString());
		}finally {
			System.out.println("in finally !!");
		}
	}

}
