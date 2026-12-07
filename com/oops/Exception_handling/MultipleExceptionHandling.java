package com.oops.Exception_handling;

import java.util.Scanner;

public class MultipleExceptionHandling {

	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        int[] numbers = {10, 20, 30, 40, 50};

	        try {
	     // 1. enter two numbers as Strings
	            System.out.print("Enter the first number: ");
	            String firstInput = scanner.nextLine();

	            System.out.print("Enter the second number: ");
	            String secondInput = scanner.nextLine();

	     // 2. Convert Strings to integers using Integer.parseInt()
	            int num1 = Integer.parseInt(firstInput);
	            int num2 = Integer.parseInt(secondInput);

	    // 3. Divide the first num by the second num
	            int divisionResult = num1 / num2;
	            System.out.println("Division Result: " + divisionResult);

	   // 4. an array index and display the element
	            System.out.print("Enter an array index (0 to 4): ");
	            String indexInput = scanner.nextLine();
	            int index = Integer.parseInt(indexInput);

	            System.out.println("Element at index " + index + ": " + numbers[index]);

	        } catch (NumberFormatException e) {
	            System.out.println("Error (NumberFormatException):enter valid integer values only");
	        } catch (ArithmeticException e) {
	            System.out.println("Error (ArithmeticException): Division by zero is not allowed");
	        } catch (ArrayIndexOutOfBoundsException e) {
	            System.out.println("Error (ArrayIndexOutOfBoundsException): Index is out of bounds");
	        } finally {
	            scanner.close();
	            System.out.println("Program execution completed");
	        }
	    }
	

}
