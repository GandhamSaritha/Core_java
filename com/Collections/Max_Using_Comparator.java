package com.Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Max_Using_Comparator {

	public static void main(String[] args) {
		List<Integer> num=new ArrayList<>();
		num.add(100);
		num.add(95);
		num.add(1);
		num.add(55);
		num.add(12);
		num.add(5);
		num.add(24);
		num.add(20);
		num.sort(Comparator.naturalOrder());
		System.out.println("Maximum Number :"+num.get(num.size()-1));
		System.out.println("Second Maximum Number:"+num.get(num.size()-2));
		num.sort(Comparator.reverseOrder());
		System.out.println("Maximum Number :"+num.get(0));
		System.out.println("Second Maximum Number:"+num.get(1));
		int max=Collections.max(num);
		System.out.println("maximum Number:"+max);
		int min=Collections.min(num);
		System.out.println("minimum Number:"+min);
		
	}

}
