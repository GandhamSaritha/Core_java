package com.oops.polymorphism;

import java.util.Scanner;

//write to print areas of triangle, rectangle, square, circle
///Formulas
//Triangle area=0.5 base*height
//circle area=pi*r^2
//rectangle area=length * breadth
//square area=side * side
public class Areas {

	void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		//for rectangle area 
		System.out.println("enter base:");
		double b=sc.nextDouble();
		System.out.println("enter height:");
		double h=sc.nextDouble();
		System.out.println("Triangle Area:"+ area(b,h));
		//for circle area
		System.out.println("Enter radius:");
		double r=sc.nextDouble();
		System.out.println("Area of circle:"+ area(r));
		//for rectangle area
		System.out.println("enter length:");
		float l=sc.nextFloat();
		System.out.println("enter breadth:");
		float br=sc.nextFloat();
		System.out.println("Area of rectangle:"+area(l,br));
		//for square area
		System.out.println("enter side:");
		int s=sc.nextInt();
		System.out.println("Area of square:"+area(s));
		sc.close();
	}
	//triangle
	double area(double b,double h) {
		return 0.5*b*h;
	}
	//circle
	double area(double r) {
		return Math.PI*r*r;
	}
	//rectangle
	float area(float l,float br) {
		return l*br;
	}
	//square
	int area(int s) {
		return s*s;
	}

}
