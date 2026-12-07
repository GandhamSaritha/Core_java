package com.oops.polymorphism;


/// it will goes to this order i.e. byte short int long float double ---> Auto promotion 
//if byte will available then goes to byte only otherwise goes to next steps 
/// flexibity: Eventhough we sending the lowest arguments with the lowest  datatype values,
///  the lowest priority datatype values highest primitive datatypes is going to send like this..
public class Methods_calling {

	public static void main(String[] args) {
		Methods_calling t=new Methods_calling();
		t.add();
		t.add(10);
		t.add(100);
		t.add('s');
	}

	void add() {
		System.out.println("no-arg add method called!!");
	}
	
	//it will be called when parameter passed i.e. 10
	void add(int a) {
		System.out.println("one-arg add method called!!");
	}
	
	//if i comment int type method then this method will called
	void add(long a) {
		System.out.println("one-arg long method called!!");
	}
	
	//if both int and long will commented then only it goes to float 
	void add(float a) {
		System.out.println("one-arg float method called!!");
	}
	
	void add(double a) {
		System.out.println("one-arg double method called!!");
	}
	
	
	//throws error if above all methods are commented bcoz 
	//integer convert to char is not possible..but char convert to integer while calling the methods
	//char(2 bytes)--> int(4 bytes)---> based on sizes auto promotion works..
	void add(char a) {
		System.out.println("one-arg char method called!!");
	}
}
