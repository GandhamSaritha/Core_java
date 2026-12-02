package com.oops.Exception_handling;

import java.util.Scanner;

public class AllExceptions_example {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		try {
			System.out.println("Try--->1");
			System.out.println("Enter first number:");
			int a=sc.nextInt();
			System.out.println("Enter second number:");
			int b=sc.nextInt();
			System.out.println("---->"+a/b);
			try {
				System.out.println("Try--->2");
				int[] arr= {10,20,30,40,50};
				System.out.println("Enter index number:");
				int index=sc.nextInt();
				System.out.println(arr[index]);	
				try {
					System.out.println("Try--->3");
					System.out.println("Enter Interger as string:");
					String c=sc.next();
					System.out.println("Enter Interger as string:");
					String d=sc.next();
					int n1=Integer.parseInt(c);
					int n2=Integer.parseInt(d);
					System.out.println("--->"+n1/n2);
				}catch(NumberFormatException e) {
					System.out.println("Catch--->3");
					System.out.println(e.toString());
				}finally {
					System.out.println("in finally-->3");
				}
			}catch(ArrayIndexOutOfBoundsException e){
				System.out.println("Catch--->2");
				System.out.println(e.getMessage());
			}finally {
				System.out.println("in finally-->2");
			}
		}catch(ArithmeticException e) {
				System.out.println("Catch--->1");
				System.out.println(e.getMessage());
		}finally {
			System.out.println("in finally--->1");
		}
	}

}
