package com.elvis.java.learning.projects;

public class ArithmeticExample {
    public static void main(String[]args){
        int a = 10, b = 5;
        System.out.println("a+b = " + (a+b));//addition
        System.out.println("a-b="+(a-b));//subtraction
        System.out.println("a*b="+(a*b));//multiplication
        System.out.println("a/b="+(a/b));//division
        System.out.println("a%b="+(a%b));//modulus

        //assignment operators
        System.out.println("a+=b:"+a);
        System.out.println("a-=b"+a);
        System.out.println("a*=b"+a);
        System.out.println("a/=b"+a);
        System.out.println("a%=b"+a);

        //relational operators
        System.out.println("a==b: "+(a==b));
        System.out.println("a!=b: "+(a!=b));
        System.out.println("a>b: "+(a>b));
        System.out.println("a<b: "+(a<b));
        System.out.println("a<=b: "+(a<=b));
        System.out.println("a>=b: "+(a>=b));

        //logical operators
        boolean A=true, B=false;
        System.out.println("A&&B: "+(A&&B));
        System.out.println("A||B: "+(A||B));
        System.out.println("!A: "+(!A));
        System.out.println("!B: "+(!B));
    }
}
