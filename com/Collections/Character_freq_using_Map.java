package com.Collections;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Scanner;

public class Character_freq_using_Map {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Statement :");
		String st=sc.nextLine();
		HashMap<Character,Integer> freq=new LinkedHashMap<>();
		for (char c: st.toCharArray()) {
			freq.put(c, freq.getOrDefault(c,0)+1);
		}
		
		for(int i=0;i<st.length();i++) {
			char ch=st.charAt(i);
			if(freq.containsKey(ch)) {
				System.out.println(ch + "-->"+ freq.get(ch));
				freq.remove(ch);
			}
		}
	}

}
