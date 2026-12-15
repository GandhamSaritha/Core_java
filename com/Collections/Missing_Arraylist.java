package com.Collections;

import java.util.ArrayList;
import java.util.List;

public class Missing_Arraylist {

	public static void main(String[] args) {
		List<Integer> n=new ArrayList<>();
		List<Integer> mis=new ArrayList<>();
		n.add(1);
		n.add(3);
		n.add(6);
		n.add(9);
		n.add(12);
		n.add(18);
		n.add(20);
		n.add(25);
		n.add(30); 
		for(int i=n.get(0);i<=n.get(n.size()-1);i++) {
			if(!n.contains(i)) {
				mis.add(i);
			}
		}
		System.out.println(mis);
	}

}
