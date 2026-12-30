package com.Multithreading;

public class Task1_Create_Thread {

	public static void main(String[] args) {
		NumberPrinter t=new NumberPrinter();
		t.start();
	}

}
class NumberPrinter extends Thread{
		
	@Override
	public void run() {
		for(int i=1;i<11;i++) {
			System.out.println(i);
		}
	}
}