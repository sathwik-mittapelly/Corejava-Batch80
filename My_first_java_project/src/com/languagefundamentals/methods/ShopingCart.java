package com.languagefundamentals.methods;

import java.util.Scanner;

public class ShopingCart {

	Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
		System.out.println("Welcome to Sathwik Shoping mall");
		
		ShopingCart s = new ShopingCart();
		double m =s.getMobileInfo();
		double w = s.watchInfo();
		
		System.out.println("Total Bill is : "+(m+w));

	}

	double getMobileInfo() {

		double totalmobileprice = 0;
		System.out.println("Enter mobile price:");
		double mb = sc.nextDouble();
		
		System.out.println("Enter mobile Qauntity:");
		double qty = sc.nextDouble();
		
		totalmobileprice = mb * qty;
		
		return totalmobileprice;
				
	}
	
	double watchInfo() {
		double totalwatchprice = 0;
		
		System.out.println("Enter watch price:");
		double wtch = sc.nextDouble();
		
		System.out.println("Enter watch Qauntity:");
		double qty = sc.nextDouble();
		
		totalwatchprice = wtch * qty;
		
		return totalwatchprice;
		
		
	}

}
