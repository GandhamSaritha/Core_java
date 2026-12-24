package com.Multithreading;

public class Student_Thread {

	public static void main(String[] args) {
		
		student s=new student(1, "saritha", 100, 100);
		student s1=new student(2, "Harika", 100, 100);
		student s2=new student(3, "Mavya", 100, 100);
		
		s.start();
		s1.start();
		s2.start();
	}
	
}
class student extends Thread{
	
	int stno;
	String stname;
	int stmarks;
	int spercentage;
	public student(int stno, String stname, int stmarks, int spercentage) {
		super();
		this.stno = stno;
		this.stname = stname;
		this.stmarks = stmarks;
		this.spercentage = spercentage;
	}
	
	@Override
	public void run() {
		System.out.println("student number:"+stno);
		System.out.println("student name:"+stname);
		System.out.println("student marks:"+stmarks);
		System.out.println("student percentage:"+spercentage);
	}
}