package com.Multithreading;

public class Task03_TwoThreads {

	public static void main(String[] args) {
		Run1 r1=new Run1();
		Run2 r2=new Run2();
		Thread t1=new Thread(r1);
		Thread t2=new Thread(r2);
		t1.start();
		t2.start();
		
	}

}
class Run1 implements Runnable{
	@Override
	public void run() {
		for(int i=1;i<=10;i++) {
			System.out.println(i);
		}
	}
}

class Run2 implements Runnable{
	@Override
	public void run() {
		for(char ch='A';ch<='J';ch++) {
			System.out.println(ch);
		}
	}
}