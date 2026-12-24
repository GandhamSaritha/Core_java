package com.Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Comparable_Student {

	public static void main(String[] args) {
 		
		Student s1= new Student(1, "saritha", 100);
		Student s2= new Student(2, "Harika", 99);
		Student s3= new Student(3, "Mavya", 97);
		Student s4= new Student(4, "Abhitha", 100);
		Student s5= new Student(5, "sunitha", 94);
		
		List<Student> L=new ArrayList<Student>();
		L.add(s1);
		L.add(s2);
		L.add(s3);
		L.add(s4);
		L.add(s5);
		
		Collections.sort(L);
		
		for(Student s:L) {
			System.out.println(s);
		}
		
	}

	


}

class Student implements Comparable<Student>{
	
	int sid;
	String sname;
	int smarks;
	
	@Override
	public String toString() {
		return "Student [sid=" + sid + ", sname=" + sname + ", smarks=" + smarks + "]";
	}

	
	public Student(int sid, String sname, int smarks) {
		this.sid = sid;
		this.sname = sname;
		this.smarks = smarks;
	}
	
	@Override
	public int compareTo(Student o) {
		if(this.smarks<o.smarks) {
			return -1;
		}else if(this.smarks>o.smarks) {
			return 1;
		}else {
			return 0;
		}
	
	}

	
}