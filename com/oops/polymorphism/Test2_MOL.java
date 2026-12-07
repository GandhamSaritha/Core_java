package com.oops.polymorphism;

public class Test2_MOL {
		
		void main(String[] args) {
			info("saritha");
		//string can convert to obj & viceversa also but first priority is String 
		//every obj default value is null
			info(null);//String method will called
		}


//		void info(String a) {
//			System.out.println("String Method Called!!");
//		}
//		
		void info(Object o) {
			System.out.println("Object Method Called!!");
		}
		//The method info(String) is ambiguous for the type Test2_MOL
		void info(Integer b) {
			System.out.println("Integer Method Called!!");//Integer method called for null compared to object method
//			but if string is there it shows ambiguity
		}
}