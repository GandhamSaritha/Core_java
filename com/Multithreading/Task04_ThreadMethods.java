package com.Multithreading;

public class Task04_ThreadMethods {

	public static void main(String[] args) {
		MyTask obj=new MyTask();
		Thread t1=new Thread(obj);
		t1.start();
		t1.run();
		System.out.println(Thread.currentThread());
		System.out.println(t1.getName());
		t1.setName("new name");
		System.out.println(t1.getName());
		Thread t2 = new Thread(obj);
		t2.setName("Second-Thread");
		t2.start();
	}
	
}

class MyTask implements Runnable{
	
	@Override
	public void run() {
		for(int i=1;i<=5;i++) {
			System.out.println(i);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		System.out.println(Thread.currentThread());
	}
}