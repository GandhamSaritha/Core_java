package com.Multithreading;

public class Task02_ImplementRunnable {

	public static void main(String[] args) {
		Stringprints obj=new Stringprints();
		Thread t =new Thread(obj);
		t.start();
	}

}
class Stringprints implements Runnable{
	
	@Override
	public void run() {
		for (int i=0;i<5;i++) {
			System.out.println("Hello java!!");
		}
	}
}