package com.Multithreading;

public class IllegalThreadState_Exception{

	public static void main(String[] args) {
		TestThread t=new TestThread();
		t.start();
		t.start();
		
	}

}
class TestThread extends Thread{
	
	
	@Override
	public void run() {
		
	}
}