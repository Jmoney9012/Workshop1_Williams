package org.example;

import java.util.Scanner;

public class Calculator3 {
    public static void main(String[] args) {
        Scanner jw = new Scanner(System.in);


        System.out.println("Enter monthly payment: ");
        double P = jw.nextDouble();

        System.out.println("Enter interest rate: ");
        double r = jw.nextDouble();

        System.out.println("Enter number of years: ");
        int  ny = jw.nextInt();

        r = r / 12 / 100;

        double result = P * ((1 - Math.pow(1 + r, -ny*12))/ r);

        System.out.println("Your present value is " + result);

    }
}
