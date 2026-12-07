package com.oops.polymorphism;

public class Var_arg_method {

	public static void main(String[] args) {
		addition(10);
		addition(10,20);
		addition(10,20,30);
		addition(10,20,30,40);
		addition(10,20,30,40,50);
		addition(10,20,30,40,50,60);
		addition1("a",10);
		addition1("b",10,20);
	}
	///var arg method: whenever u have the values are same datatype u can pass any number 
	/// var arg must be the last parameter
	///u cannot send w var arg in a method 
//	private static void addition(int... i) {
//		System.out.println("sum is:"+ i);
//	}
	
	private static void addition(int... values) {
		int sum =0;
		for(int i : values) {
			sum =sum +i;
		}
		System.out.println("sum is:"+sum);
	}
	
	private static void addition1(String s,int... values) {
		int sum =0;
		for(int i : values) {
			sum =sum +i;
		}
		System.out.println("sum is:"+sum);
	}
}
