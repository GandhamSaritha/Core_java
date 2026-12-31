package com.Multithreading;

public class Using_Join {

	public static void main(String[] args) {
		
		JThread1 t1=new JThread1();
		JThread3 t3=new JThread3();
		JThread2 t2=new JThread2(t3);
		t1.start();
		t2.start();
		t3.start();
	}

}

class JThread1 extends Thread{
	@Override
	public void run() {
		int sum=0;
		for(int i=0;i<50;i++) {
			System.out.println("t1:"+i);
			sum+=i;
		}
		System.out.println("Sum of t1:"+sum);
	}
}

class JThread2 extends Thread{
	JThread3 t3;
	
	public JThread2(JThread3 t3) {
		this.t3=t3;
	}
	@Override
	public void run() {
		int sum=0;
		for(int i=50;i<100;i++) {
			if(i==75) {
				try {
					t3.join();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
			System.out.println("t2:"+i);
			sum+=i;
		}
		System.out.println("Sum of t2:"+sum);
	}
}

class JThread3 extends Thread{
	@Override
	public void run() {
		int sum=0;
		for(int i=100;i<150;i++) {
			System.out.println("t3:"+i);
			sum+=i;
		}
		System.out.println("Sum of t3:"+sum);
	}
}