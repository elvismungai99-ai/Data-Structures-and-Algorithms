package com.elvis.java.learning.projects;

import java.util.Scanner;
public class Withdrawal {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.println("Input X");
        int X = obj.nextInt();
        if (X <= 0){
        System.out.println("Invalid");
    }else if(X<20000){
            System.out.println("Insufficient funds");
        }
        else {
            System.out.println("Withdrawal Approved");
        }
        if (X < 5000) {
        System.out.println("Standard Transaction");
    }else if(X<=10000){
            System.out.println("Transaction Verified");
        }
        else{
            System.out.println("High Value Transaction");
        }
        }

    }