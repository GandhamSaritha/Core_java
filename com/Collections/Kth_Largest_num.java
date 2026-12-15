package com.Collections;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Kth_Largest_num {

	public static void main(String[] args) {
		List<Integer> num=new ArrayList<>();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Kth number:");
		int k=sc.nextInt();
		num.add(100);
		num.add(95);
		num.add(1);
		num.add(55);
		num.add(12);
		num.add(5);
		num.add(24);
		num.add(20);
		int first_max=num.get(0);
		for(int i=0;i<num.size();i++) {
			if(num.get(i)>first_max) {
				first_max=num.get(i);
			}
		}
		System.out.println("1st largest Number:"+first_max);
		int sec_max=0;
        for(int i=0;i<num.size();i++) {
			if(num.get(i)<first_max && num.get(i)>sec_max) {
				sec_max=num.get(i);
			}
	
		}
        System.out.println("th Largest Number:");
		}
	

}
