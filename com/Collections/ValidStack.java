package com.Collections;

import java.util.Scanner;
import java.util.Stack;

public class ValidStack {

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter brackets: ");
	        String s = sc.nextLine();

	        Stack<Character> stack = new Stack<>();

	        for (char ch : s.toCharArray()) {
	            if (ch == '(') {
	                stack.push(')');
	            } else if (ch == '{') {
	                stack.push('}');
	            } else if (ch == '[') {
	                stack.push(']');
	            } else if (stack.isEmpty() || stack.pop() != ch) {
	                System.out.println(false);
	                return;
	            }
	        }

	        System.out.println(stack.isEmpty());
	    }
	}
