package com.langfundamentals.constructors;

import java.util.Scanner;

public class MobileBill {
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter Mobile_model:");
		String model = scanner.nextLine();
		System.out.println("Enter Mobile_price:");
		double price= scanner.nextDouble();
		System.out.println("Enter Quantity:");
		int quantity = scanner.nextInt();
		System.out.println("Enter delivery_charges:");
		int charges = scanner.nextInt();
		
		
		System.out.println("Mobile_model:"+ model);
		System.out.println("Mobile_price:"+ price);
		System.out.println("Quantity:"+ quantity);
	}

}
