package com.Multithreading;

public class Task05_ThreadPriority {

	public static void main(String[] args) {
		Priority p1=new Priority();
		Thread t1=new Thread(p1);
		Thread t2=new Thread(p1);
		Thread t3=new Thread(p1);
		t1.setPriority(Thread.MIN_PRIORITY);
		t2.setPriority(Thread.NORM_PRIORITY);
		t3.setPriority(Thread.MAX_PRIORITY);
		t1.setName("Minimum");
		t2.setName("Normal");
		t3.setName("Maximum");
		t1.start();
		t2.start();
		t3.start();
	}

}
class Priority implements Runnable{
	@Override
	public void run() {
		for(int i = 1; i <= 5; i++) {
			System.out.println(Thread.currentThread().getName());
			System.out.println(Thread.currentThread().getPriority());
			System.out.println(i);
		}
	}
}