package com.Multithreading;

public class Multiple_Threads {

	public static void main(String[] args) {
		
		Thread1 t1=new Thread1();
		Thread2 t2=new Thread2();
		t1.start();
		t2.start();
	}

}

class Thread1 extends Thread{
	
	@Override
	public void run() {
		
		for(int i=1;i<=20;i++) {
			if(i % 2 ==0) {
				System.out.println("Even Numbers:"+i);
			}
		}
	}
}

class Thread2 extends Thread{
	
	@Override
	public void run() {
		
		for(int i=0;i<20;i++) {
			if(i % 2 !=0) {
				System.out.println("Odd Numbers:"+i);
			}
		}
	}
	
}