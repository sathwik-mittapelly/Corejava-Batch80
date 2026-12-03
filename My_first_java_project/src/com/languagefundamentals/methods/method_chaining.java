package com.languagefundamentals.methods;

import java.util.Scanner;

/*
Java:

1.Write a Java program to perform addition, subtraction, multiplication, and division using four separate user-defined methods.
Each method should accept two integer parameters. 
Call only one method from the main() method.
display all four results.
*/

public class method_chaining {

	static int addition(int value1, int value2) {

		int sum = value1 + value2;
		System.out.println("Addition: " + sum);

		subtraction(value1, value2);

		return sum;
	}

	static int subtraction(int value1, int value2) {

		int sub = value1 - value2;
		System.out.println("Subtraction: " + sub);

		multiplication(value1, value2);

		return sub;
	}

	static int multiplication(int value1, int value2) {

		int mul = value1 * value2;
		System.out.println("Multiplication: " + mul);

		division(value1, value2);

		return mul;
	}

	static int division(int value1, int value2) {

		int div = value1 / value2;
		System.out.println("Division: " + div);

		return div;
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter first number:");
		int value1 = sc.nextInt();

		System.out.println("Enter second number");
		int value2 = sc.nextInt();

		addition(value1, value2);

		sc.close();
	}
}

/*
 * 
 * Important concept to understand Call only one method from main().
 * 
 * That means: 
 * - main() calls only addition().
 * - addition() calls subtraction().
 * - subtraction() calls multiplication(). 
 * - multiplication() calls division().
 * 
 * This is called method calling (method chaining).
 * 
 */