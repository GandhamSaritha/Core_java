package com.Collections;

import java.util.ArrayList;
import java.util.List;

public class Merge_and_Sort {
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
		for(int i=0;i<list2.size();i++) {
			list1.add(list2.get(i));
		}
		System.out.println("Merged list:"+list1);
		for(int i=0;i<list1.size();i++) {
			for(int j=0;j<list1.size()-1-i;j++) {
				if(list1.get(j)>list1.get(j+1)) {
					int temp=list1.get(j);
					list1.set(j,list1.get(j+1));
					list1.set(j+1, temp);
				}
			}
		}
		System.out.println("After sorting:"+list1);
	}

}
