package com.languagefundamentals.methods; //lab

//class student

/*
fields:
	stname
	id
	m1
	m2
	m3
    total 
	

methods:
	read marks - without arg & without return type
	calculate total - without arg & with return type
	displayresult - with arg & without return type
	(total, avg)
					
*/

//Class Student
public class Student1 {

	// Fields
	int id = 80;
	String name = "sathwik";

	// Three subjects
	int java = 100;
	int python = 99;
	int sql = 98;

	int total = java + python + sql;

	// Without argument and without return type
	void readmarks() {
		System.out.println("Java Marks: " + java);
		System.out.println("Python Marks: " + python);
		System.out.println("SQL Marks: " + sql);
	}

	// Without argument and with return type
	int calculatetotal() {
		int avg = total / 3;

		displayinfo(total, avg);

		return total;
	}

	// With arguments and without return type
	void displayinfo(int total, int avg) {
		System.out.println("\nStudent Name: " + name);
		System.out.println("Student ID: " + id);
		System.out.println("Total Marks: " + total);
		System.out.println("Average Marks: " + avg);
	}

	// Main method
	public static void main(String[] args) {

		Student1 s = new Student1();
		s.readmarks();
		s.calculatetotal();
	}
}