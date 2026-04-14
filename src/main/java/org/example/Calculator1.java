package org.example;

import java.util.Scanner;

public class Calculator1 {
    public static void main(String[] args) {

        //p = principal
        //r = interest rate
        //t = loan length
        //y = how many years
        //ny = loan in years
        //ai = annual interest rate
        //M = P × (i * (1 + i)^n / ( (1 + i)^n ) - 1)


        System.out.println("--Mortgage Calculator--");
        Scanner jw = new Scanner(System.in);
        System.out.println("Enter principal amount: ");
        double p = jw.nextDouble();

        System.out.println("Enter interest rate: ");
        double r = jw.nextDouble();

        System.out.println("Enter number of years: ");
        double ny = jw.nextDouble();


        r = (r/12)/100;
        ny = ny*12;

        double P = p * (r * Math.pow(1 + r,ny )) / (Math.pow(1 + r,ny) - 1);


        double ai = (P*ny) - p;

        System.out.println("Your total monthly payment is " + P);
        System.out.println("Your annual interest rate is " + ai);

    }

}
