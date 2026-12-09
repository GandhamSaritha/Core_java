package com.oops.Exception_handling;

import java.util.Scanner;

public class Vechile_Registration {

	public static void main(String[] args) throws Exception {
		try(Scanner sc=new Scanner(System.in)){
			System.out.println("Enter age of customer:");
			int age=sc.nextInt();
			if(age>=18) {
				System.out.println("Your age fits for proced to nxt process!!");
				System.out.println("Driving Test begins!!!");
				System.out.println("Enter test is qualified ---> true or -->false");
				boolean status=sc.nextBoolean();
				if(status==true) {
					System.out.println("You pass the driving test !!!");
					System.out.println("License approved...");
					System.out.println("Enter your License number");
					String str=sc.next();
					if(str.length()>=8) {
						System.out.println("Your License Number is valid !!");
						System.out.println("Pay the License Registration amount");
						double amount=sc.nextDouble();
						if(amount>=1500) {
							System.out.println("Your Registration Successfull!!");
						}else {
							throw new Exception(" InsufficientAmountException ");
						}
					}else {
						throw new Exception("InvalidLicenseNumberException ");
					}
				}else { 
					throw new Exception("DrivingTestNotQualifiedException !!");
				}
				
			}else {
				throw new Exception(" InvalidAgeForRegistratonException !!");
			}
		}
	}

}
