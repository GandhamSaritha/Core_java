package com.oops.Exception_handling;

import java.util.Scanner;

public class Patient_Custom_Excep {
	
	public static void main(String[] args) throws Exception {
		try(Scanner sc=new Scanner(System.in)) {
			System.out.println("Enter patient id:");
			int p_id=sc.nextInt();
			if(p_id>0) {
				System.out.println("Whats your problem!!");
				System.out.println("Tell me the reason for appointing that related doctor:");
				String reason=sc.next();
				if (reason != null && !reason.matches(".*[0-9].*")) {
					System.out.println("ok !! go to that room doctor is there!!");
					System.out.println("After some time.... they returned !!");
					System.out.println("For Pay the bill,, from ur account --> scan this QR!!");
					double bill=sc.nextDouble();
					if(bill>0) {
						System.out.println("Thank you!! Go Home safely..");
					}else {
						throw new Exception("Invalid Amount");
					}
				}else {
					throw new Exception("Invalid Reason!!");
				}
			}else {
				throw new Exception("Sorry!! your id is invalid!!");
			}
			
		}
	}

}
