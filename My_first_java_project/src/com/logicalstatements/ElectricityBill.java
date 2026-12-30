package com.logicalstatements;

import java.util.Scanner;

//*JAVA*:
//
//1.Write a Java program to calculate the electricity bill based on the type of customer using a switch statement.
//
//Requirements:
//1. Accept the customer type from the user.
//2. Accept the number of electricity units consumed.
//3. Calculate the bill based on the customer type.
//4. Display the customer type, consumed units and total bill amount.
//5. 
//Electricity Bill: Accept the type of customer (Domestic, Commercial, Industrial) and calculate the bill based on different rates.
//
//Electricity Charges:
//Customer Type	Rate per Unit
//Domestic	₹5
//Commercial	₹8
//Industrial	₹10

public class ElectricityBill {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Customer Type (Domestic / Commercial / Industrial):");
		String customerType = sc.next().toLowerCase();

		System.out.println("Enter Electricity Units Consumed:");
		int units = sc.nextInt();

		int rate = 0;
		double totalBill = 0;

		switch (customerType) {

		case "domestic" -> rate = 5;

		case "commercial" -> rate = 8;

		case "industrial" -> rate = 10;

		default -> System.out.println("Invalid Customer Type!");
		}

		if (rate != 0) {

			totalBill = units * rate;

			System.out.println("\n----- Electricity Bill -----");
			System.out.println("Customer Type : " + customerType);
			System.out.println("Units Consumed: " + units);
			System.out.println("Rate Per Unit : Rs." + rate);
			System.out.println("Total Bill    : Rs." + totalBill);
		}

		sc.close();
	}
}
