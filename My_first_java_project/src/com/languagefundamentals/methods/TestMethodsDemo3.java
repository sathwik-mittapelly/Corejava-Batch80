package com.languagefundamentals.methods;

//ii) No-return_type & With Parameters: BODMAS 
public class TestMethodsDemo3 {

	public static void addition(int a, int b) {
		System.out.println("Addition method called");
		System.out.println("sum of two numbers is : " + (a + b)); // string plus anything is string-->2030
	}

	public static void subtraction(float x, int y) {
		System.out.println("subtraction method called  ");
		//// The operator - is undefined for the argument type(s) String, float
//		System.out.println("Difference between two numbers is : " + x-a);
		System.out.println("Difference between two numbers is : " + (y - x));
	}

	public static void multiplication(float a, float b, float c) {
		System.out.println("multiplication method called");
		System.out.println("product of two numbers is : " + a * b * c);

	}

	public static void division(float a, float b, float c) {
		System.out.println("division method called");
		System.out.println("Quotient of two numbers is : " + (a / b * c));

	}

	public static void modulus(double a, double b) {
		System.out.println("modulus method called");
		System.out.println("Reminder of two numbers is : " + (a % b));

	}

	public static void main(String[] args) {
		System.out.println("main method started");

		addition(20, 30); // 20 and 30 are arguments --> call by value
		subtraction(20, 30);
		multiplication(2, 4, 6); // int can convert float
		division(8, 2, 5);
		modulus(99,6);
		
		System.out.println("main method ended");
	}

}
