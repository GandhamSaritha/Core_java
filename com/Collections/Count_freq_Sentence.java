package com.Collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Count_freq_Sentence {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a sentence:");
		String sent=sc.nextLine();
		String[] words=sent.split(" ");
		Map<String, Integer> count=new HashMap<>();
		for(String w:words) {
			 count.put(w, count.getOrDefault(w, 0)+1);
		}
		
		
		for (Map.Entry<String, Integer> entry : count.entrySet()) {
		    System.out.println(entry.getKey() + " : " + entry.getValue());
			
		}

	}

}
