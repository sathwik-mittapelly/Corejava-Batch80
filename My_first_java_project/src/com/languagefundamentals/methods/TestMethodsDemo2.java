package com.languagefundamentals.methods;

/// i) No-return type & No Parameters In Java + - */ % are the
/// Arithmetic Operators.
//WAP calculate the values using methods..?  
public class TestMethodsDemo2 {

	void addition() {
		System.out.println("Addition method called");
		int a = 10;
		int b = 30;
		System.out.println(a + b);

	}

	void subtraction() {
		System.out.println("Subtraction method called");
		int a = 10;
		int b = 30;
		System.out.println(a - b);
	}

	void multiplication() {
		System.out.println("Multiplication method called");
		int a = 10;
		int b = 30;
		System.out.println(a * b);
	}

	// Division will give you Quotient
	void division() {
		System.out.println("Division method called");
		int a = 10;
		int b = 20;
		System.out.println(a / b);
	}

	// Modulus will give you remainder 98%8 = 2
	// 56%76 = 56
	// 56/76 = 0
	void modulus() {
		System.out.println("Modulus method called");
		int a = 98;
		int b = 8;
		System.out.println(a % b);
	}

	public static void main(String[] args) {
		System.out.println("main methos started");
		TestMethodsDemo2 t1 = new TestMethodsDemo2();
		t1.addition();
		t1.subtraction();
		t1.multiplication();
		t1.division();
		t1.modulus();
		System.out.println("main methos ended");

	}

}
