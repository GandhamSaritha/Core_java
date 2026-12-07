package com.oops.polymorphism;

public class TestPoly1 {
// whatever we want to pass, we can pass but all methods doing the same job
//job:printing the statements and skips the next line and go through the next lines
//so doing the same job with different types of parameters ----> method Overloading..
///In a same class we cannot write same method name & same parameters
	public static void main(String[] args) {
		TestPoly1 t=new TestPoly1();
		System.out.println("Polymorphism starts...");//String
		System.out.println(500);//int
		System.out.println(9848948283L);//long
		System.out.println(5.2F);//float
		System.out.println(398.55D);//double
		System.out.println('s');//char
		System.out.println(true);//boolean
		char[] ch= {'s','a','r','i','t','h','a'};
		System.out.println(ch);//saritha
		System.out.println();//next line (Terminates the current line by writing the line separator string)
		byte b=59;
		System.out.println(b);//auto type caste (byte can convert into int)
		
		
	}

}
