package com.oops.Exception_handling;

import java.util.Scanner;

public class InputMismatchException {

	public static void main(String[] args) {
		System.out.println("main method strated ");
		Scanner sc = new Scanner(System.in);

		try {
			System.out.println("Enter a number  : ");
			int a = sc.nextInt();

			System.out.println("Enter another number :");
			int b = sc.nextInt();

			System.out.println(a / b);
		} catch (ArithmeticException e) {
			System.out.println("in catch");
			e.printStackTrace();// Prints this throwable and its backtrace to the standard error stream
		} catch (java.util.InputMismatchException e) {
			e.printStackTrace();// Prints this throwable and its backtrace to the standard error stream
		}

		System.out.println("main method ended ");
		System.out.println("main method ended ");
	}
}
