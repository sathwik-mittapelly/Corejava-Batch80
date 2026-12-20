package com.logicalstatements;

import java.util.Scanner;

//program to check whether given number is divisible by both 3,11 or not
public class DivisibleBytwoNum {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

//		1.take a number
		System.out.print("Enter a number: ");
		int num = sc.nextInt();

//		2. divide given number by both 3,11
//		3.check both remainders are zero or not
//		4.if yes print divisible else print not divisible

		if (num % 3 == 0 && num % 11 == 0) {
			System.out.println("Yes given number " + num + " is divisible by both 3, 11");
		} else {
			System.out.println("No given number " + num + " is not divisible by 3,11");
		}
	}

}
