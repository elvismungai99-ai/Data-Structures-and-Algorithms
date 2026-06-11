package com.elvis.java.learning.projects;

import java.util.Scanner;

public class TestIfStatement {
    public static void main(String[]args){
        Scanner Obj = new Scanner(System.in);
        System.out.println("Input X");
        int x = Obj.nextInt();
        if (x<20) {
            System.out.println("This is If Statement");

        }else{
            System.out.println("This is else Statement");
            if (x>=30) {
                System.out.println("Value of x is >=30");
            }else if (x==40) {
                System.out.println("Value is 40");
            }else {
                System.out.println("This is else ");
                }
            }
        }
    }

