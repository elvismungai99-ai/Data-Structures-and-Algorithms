package com.elvis.java.learning.projects;

import java.math.BigDecimal;
import java.util.Scanner;
public class DataTypes {
    public static void main(String[]args){
        Scanner Sc= new Scanner(System.in);
        System.out.println("Enter a double value");
        double doubleValue=Sc.nextDouble();
        System.out.println("doubleValue"+doubleValue);
        System.out.println("Enter a float value");
        float floatValue=Sc.nextFloat();
        System.out.println("floatValue"+floatValue);
        System.out.println("Enter a byte value");
        byte byteValue=Sc.nextByte();
        System.out.println("byteValue"+byteValue);
        System.out.println("Enter a boolean value");
        boolean booleanValue=Sc.nextBoolean();
        System.out.println("booleanValue"+booleanValue);
        System.out.print("Enter a BigDecimal value");
        BigDecimal bigDecimalValue=Sc.nextBigDecimal();
        System.out.println("bigDecimalValue"+bigDecimalValue);

    }
}
