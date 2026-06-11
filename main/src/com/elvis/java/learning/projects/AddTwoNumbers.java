package com.elvis.java.learning.projects;

import java.util.Scanner;
public class AddTwoNumbers {
    public static void main(String[]args){
        Scanner Sc = new Scanner(System.in);
        System.out.println("Enter the firstNumber:");
        int num1 =Sc.nextInt();
        System.out.println("Enter the second number:");
        int num2 =Sc.nextInt();
        int sum=num1+num2;
        System.out.println("The sum of"+num1+"and"+num2+"="+sum);
    }
}
