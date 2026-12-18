package com.logicalstatements;

import java.util.Scanner;

public class Day {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a day: ");
		String day = sc.nextLine();
		
		switch(day) {
		
		case "mon" -> System.out.println("monday is refresh day");
		case "tue", "wed", "thur" -> System.out.println("Normal days to work");
		case "fri" -> System.out.println("Week mode starting day");
		case "sat", "sun" -> System.out.println("Weeked days");
		default -> System.out.println("Enter Day is not allowed");
		}
		
	}

}
