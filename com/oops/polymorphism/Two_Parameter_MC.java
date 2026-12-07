package com.oops.polymorphism;

public class Two_Parameter_MC {

	void main(String[] args) {
		addition(10,20);
	
	}
		
	void addition(int a, int b) {
		System.out.println("method int a & b called!!");
	}
//	
//The method addition(int, float) is ambigious for the Type
//	void addition(int a, float b) {
//		System.out.println("method int a & float b called!!");
//	}
	
//	void addition(float a, float b) {
//		System.out.println("method int a & float b called!!");
//	}
//	
//	void addition(float a, int b) {
//		System.out.println("method int a & int b called!!");
//	}
}
