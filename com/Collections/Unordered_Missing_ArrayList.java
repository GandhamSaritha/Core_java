package com.Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Unordered_Missing_ArrayList {

	public static void main(String[] args) {
		List<Integer> numbers=new ArrayList<>(); 
		List<Integer> missing_num=new ArrayList<>(); 
		numbers.add(110);
		numbers.add(100);
		numbers.add(75);
		numbers.add(99);
		numbers.add(85);
		int min=Collections.min(numbers);
		int max=Collections.max(numbers);
		for (int i = min; i <= max; i++) {
            if (!numbers.contains(i)) {
                missing_num.add(i);
            }
        }

        System.out.println("Original List: " + numbers);
        System.out.println("Missing Numbers: " + missing_num);
	}

}
