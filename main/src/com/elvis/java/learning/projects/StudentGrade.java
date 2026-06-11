package com.elvis.java.learning.projects;

import java.util.Scanner;
public class StudentGrade {
    public static void main(String[]args){
        Scanner obj=new Scanner(System.in);
        System.out.println("Input x");
        int x = obj.nextInt();
        if (x<0||x>100) {
            System.out.println("invalid output");
        }else{

        if (x>=40) {
            System.out.println("passed");
        }else{
            System.out.println("failed");
        }
        if (x>=70) {
            System.out.println("The student has passed: " + "Grade A");
        }else if (x>=60) {
                System.out.println("The student has passed: " + "Grade B");
            } else if (x>=50){
                System.out.println("The student has passed: "+ "Grade C");
                }else if(x>=40){
                    System.out.println("The student has passed: "+ "Grade D");

                    }
                }


                }
                }


