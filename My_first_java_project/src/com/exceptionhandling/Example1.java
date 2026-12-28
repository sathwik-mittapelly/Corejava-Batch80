
package com.exceptionhandling;

public class Example1 {

    public static void main(String[] args) {

        int a = 10;
        int b = 0;

        try {
            int c = a / b;
            System.out.println(c);
        }
        catch (ArithmeticException e) {

            // Displays only the exception message
            // System.out.println(e.getMessage());

            // Displays exception name and message
            // System.out.println(e.toString());

            // Displays complete exception details
            e.printStackTrace();
        }
    }
}
