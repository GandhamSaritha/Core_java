package com.Multithreading;

public class Employee_Thread {

	public static void main(String[] args) {
		Employee e=new Employee(1,"saritha",60000);
		Employee e1=new Employee(2,"Bhanu",80000);
		Employee e2=new Employee(3,"Nandhu",100000);
		
		e.start();
		e1.start();
		e2.start();
		
	}
}

class Employee extends Thread{
	
	int eno;
	String ename;
	double esal;
	
	public Employee(int no,String name,double sal) {
		this.eno=no;
		this.ename=name;
		this.esal=sal;
	}
		
	@Override
	public void run() {
		System.out.println("Employee id:"+eno);
		System.out.println("Employee name:"+ename);
		System.out.println("Employee salary:"+esal);
	}
}