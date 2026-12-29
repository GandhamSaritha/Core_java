package com.Multithreading;

public class Loading_Screen_Thread {

	public static void main(String[] args) {
		
		Thread3 t1=new Thread3();
		Thread4 t2=new Thread4();
		t1.start();
		t2.start();
	}

}

class Thread3 extends Thread{
	
	@Override
	public void run() {
		
		for(int i=0;i<5;i++) {
			System.out.println("Loading...");
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
			System.out.println(e.getMessage());
			}
		}
	}
	
}

class Thread4 extends Thread{
	
	@Override
	public void run() {
		for(int i=0;i<3;i++) {
			System.out.println("Please wait....");
			try {
				Thread.sleep(2000);
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
	
}