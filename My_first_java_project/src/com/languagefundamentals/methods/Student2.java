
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
	- read marks - without arg & without return type
	- calculate total - without arg & with return type
	- displayresult - with arg & without return type
	  ( stname,stid,total, avg)
					
*/
package com.languagefundamentals.methods; //lab

import java.util.Scanner;

//reading input from console
public class Student2 {

	// Fields
	String Stname;
	int stid;

	int pythonMarks;
	int javaMarks;
	int mySql;

	int total;

	// readmarks - without argument & without return type
	void readmarks() {

		System.out.println("Python marks is: " + pythonMarks);
		System.out.println("Java marks is: " + javaMarks);
		System.out.println("MySQL marks is: " + mySql);
	}

	// calculatetotal - without argument & with return type
	int calculatetotal() {

		total = pythonMarks + javaMarks + mySql;

		float avg = total / 3;

		displayresult(total, avg);

		return total;
	}

	// displayresult - with arguments & without return type
	void displayresult(int total, float avg) {

		System.out.println("\nName of the student is: " + Stname);
		System.out.println("The student ID is: " + stid);
		System.out.println("The total marks are: " + total);
		System.out.println("The average is: " + avg);
	}

	// Main method
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		Student2 s = new Student2();

		System.out.println("Enter student name:");
		s.Stname = sc.nextLine();

		System.out.println("Enter student ID:");
		s.stid = sc.nextInt();

		System.out.println("Enter Python marks:");
		s.pythonMarks = sc.nextInt();

		System.out.println("Enter Java marks:");
		s.javaMarks = sc.nextInt();

		System.out.println("Enter MySQL marks:");
		s.mySql = sc.nextInt();

		// Calling readmarks()
		s.readmarks();

		// Calling calculatetotal()
		s.calculatetotal();

		sc.close();
	}
}
