package com.languagefundamentals.methods;

class Student {
	int sId;
	String sName;
	int age;

}

public class TestMethodsDemo6 {

	// Factory methods
	Student getStudent() {
		Student s1 = new Student();
		s1.sId = 80;
		s1.sName = "sathwik";
		s1.age = 22;

		return s1;
	}

	public static void main(String[] args) {
		System.out.println("main method is started");
		TestMethodsDemo6 t = new TestMethodsDemo6();

		Student result = t.getStudent();
		System.out.println(result.sId);
		System.out.println(result.sName);
		System.out.println(result.age);

		t.sendStudentData(result);
		System.out.println("main method is ended");

	}

	void sendStudentData(Student receive) {
		System.out.println("Student Data received");
		System.out.println(receive.sId);
		System.out.println(receive.sName);
		System.out.println(receive.age);

	}

}
