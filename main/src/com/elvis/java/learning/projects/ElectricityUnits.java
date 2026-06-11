package com.elvis.java.learning.projects;

import java.util.Scanner;
public class ElectricityUnits {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Input X");
        int X = scanner.nextInt();
        double totalBill = 0;
        double surcharge = 0;
        if (X <= 0) {
            System.out.println("Invalid");
        } else {
            if (X <= 50) {
                totalBill = (X * 15);
            } else if (X <= 150) {
                totalBill = (50 * 15) + ((X - 50) * 20);
            } else {
                totalBill = (50 * 15) + (100 * 20) + ((X - 150) * 25);
            }
            if (totalBill > 10000) {
               totalBill=totalBill+(totalBill*0.05);
                surcharge = totalBill * 0.05;
            }
            System.out.println("Units Consumed: "+X);
            System.out.println("Totalbill:ksh "+totalBill);
            System.out.println("Surcharge Applied: ksh "+surcharge);
        }
    }
}
