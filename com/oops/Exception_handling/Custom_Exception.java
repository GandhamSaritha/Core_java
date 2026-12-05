package com.oops.Exception_handling;

import java.util.Scanner;

public class Custom_Exception {
	static void hello() throws Exception {
		System.out.println("hello ");
	}

	public static void main(String[] args) throws Exception {

		System.out.println("main method tarte d");

		hello();

		try (Scanner sc = new Scanner(System.in)) {
			System.out.println("Please Enter your age");
			int age = sc.nextInt();

			if (age > 18) {
				System.out.println("You are eligible for Paradise movie");
				System.out.println("You are eligible for Driving or Voting ");
			} else {
				throw new Exception("Babu niku inka time undi ra !!");
			}
		}
	}
}
