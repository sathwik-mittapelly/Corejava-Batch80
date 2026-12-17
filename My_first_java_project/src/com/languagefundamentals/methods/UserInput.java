
package com.languagefundamentals.methods;

import java.util.Scanner; // Import Scanner class to get user input

/// Getting user input from the console

public class UserInput {

    public static void main(String[] args) {

        // Creating Scanner object to read input from the keyboard
        Scanner scanner = new Scanner(System.in); // After Scanner give space and press ctrl+space button it will give ref variable

        // Asking the user to enter their name
        System.out.println("What is your name?");

        // Reading the user's name as a String
        String name = scanner.nextLine();

        // Displaying a greeting using printf()
        System.out.printf("Hey! %s, How are you ?\n", name);

        // Reading the user's response
        String status = scanner.nextLine();

        // Asking the user to enter their age
        System.out.println("What is your age?");

        // Reading the user's age as an integer
        int age = scanner.nextInt();

        // Displaying a thank-you message
        System.out.println("Thank you for the Information");

        // Closing the Scanner object
        scanner.close();
    }
}