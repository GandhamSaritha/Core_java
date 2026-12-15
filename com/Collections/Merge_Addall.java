package com.Collections;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Merge_Addall {

	public static void main(String[] args) {
		List<Integer> list1=new ArrayList<>();
		List<Integer> list2=new ArrayList<>();
		list1.add(12);
		list1.add(5);
		list1.add(20);
		list1.add(24);
		list2.add(3);
		list2.add(8);
		list2.add(4);
		list2.add(22);
		list2.add(7);
		list1.addAll(list2);
		System.out.println("Merge data:"+list1);
		list1.sort(Comparator.naturalOrder());
		System.out.println("After Sorting:"+list1);
	}

}
