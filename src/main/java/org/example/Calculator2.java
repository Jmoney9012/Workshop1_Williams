package org.example;

import java.util.Scanner;

public class Calculator2 {
    public static void main(String[] args) {
        System.out.println("--Future Calculator--");
        Scanner jw = new Scanner(System.in);
        System.out.println("Enter initial amount: ");
        double p = jw.nextDouble();

        System.out.println("Enter interest rate: ");
        double r = jw.nextDouble();

        System.out.println("Enter number of years: ");
        int  ny = jw.nextInt();

        //FV = P(1 + r/n)^(n*t)

        r = r/100;

        double futureValue = p * Math.pow( 1 + r/365, 365 * ny);
        double t = futureValue - p;
        System.out.println(" Your future value is " + futureValue);
        System.out.println(" Your future total interest  is " + t);








    }

}
