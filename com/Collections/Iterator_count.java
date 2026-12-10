package com.Collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class Iterator_count {

	public static void main(String[] args) {
		Collection<Integer> i = new ArrayList<>();
		int even_count=0;
		int odd_count=0;
		i.add(10);
		i.add(20);
		i.add(30);
		i.add(40);
		i.add(50);
		i.add(25);
		i.add(59);
		System.out.println(i);
		
		Iterator<Integer> itr=i.iterator();
		while(itr.hasNext()) {
			int x=itr.next();
			if (x % 2==0) {
				even_count++;
			}else {
				odd_count++;
			}
		}
		System.out.println(even_count);
		System.out.println(odd_count);
		}

}
