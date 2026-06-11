package com.elvis.java.learning.projects;

import java.util.Scanner;
public class Grading {
    public static void main(String[]args){
        Scanner scanner=new Scanner(System.in);
        System.out.println("Registration Status(true/false)");
        boolean isRegistered=scanner.nextBoolean();
        System.out.println("Exam score (0-100):");
        System.out.println("Input score");
        int score=scanner.nextInt();
        if(!isRegistered) {
            System.out.println("Access Denied: student not registered");
        }
        else if(score<0||score>100) {
            System.out.println("Invalid");
        }
        else{
            System.out.println("Access given: view results");

           if (score>=40) {
                System.out.println("Pass");
            }else{
                System.out.println("Fail");
                if (score>=75) {
                    System.out.println("Distinction");
                }else if(score>=60) {
                    System.out.println("Credit");
                }else if(score>=50) {
                    System.out.println("Pass");
                }else {
                    System.out.println("Fail");
                }

            }

        }
    }
}

