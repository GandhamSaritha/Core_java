package com.oops.Exception_handling;

public class Unchecked_exception {
	    public static void main(String[] args) {
	        
// 1. Handling ArithmeticException (Division by zero)
	        try {
	            int a = 10;
	            int b = 0;
	            int result = a / b; 
	            System.out.println("Result: " + result);
	        } catch (ArithmeticException e) {
	            System.out.println("ArithmeticException: Cannot divide by zero.");
	            System.out.println(e.getMessage());
	        }

// 2. Handling NullPointerException (Calling method on a null object)
	        try {
	            String str = null;
	            System.out.println("String length: " + str.length());
	        } catch (NullPointerException e) {
	            System.out.println("NullPointerException: Object reference is null.");
	            System.out.println(e.getMessage());
	        }

// 3. Handling ArrayIndexOutOfBoundsException (Accessing invalid index)
	        try {
	            int[] numbers = {10, 20, 30};
	            System.out.println("Element at index 5: " + numbers[5]);
	        } catch (ArrayIndexOutOfBoundsException e) {
	            System.out.println("ArrayIndexOutOfBoundsException: Index does not exist.");
	            System.out.println(e.getMessage());
	        }

	    }
	

}
