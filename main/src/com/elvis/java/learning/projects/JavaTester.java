package com.elvis.java.learning.projects;

public class JavaTester {//this is a code for testing data types
    public static void main(String[]args){
        byte byteValue1=2;
        byte byteValue2=6;
        byte byteResult=(byte)(byteValue1+byteValue2);
        System.out.println("Byte: "+ byteResult);
        short shortValue1=2;
        short shortValue2=4;
        short shortResult=(short)(shortValue1+shortValue2);
        System.out.println("short "+shortResult);
        int intValue1=2;
        int intValue2=4;
        int intResult=intValue1+intValue2;
        System.out.println("int:"+intResult);
        long longValue1=2;
        long longValue2=4;
        long longResult=longValue1+longValue2;
        System.out.println("long"+longResult);
        float floatValue1= 2.0f;
        float floatValue2= 4.0f;
        float floatResult=floatValue1+floatValue2;
        System.out.println("float"+floatResult);
        double doubleValue1= 2.0;
        double doubleValue2= 4.0;
        double doubleResult=doubleValue1+doubleValue2;
        System.out.println("double"+doubleResult);
        boolean boolValue1=true;
        System.out.println("boolean"+boolValue1);
        char charValue='A';
        System.out.println("char"+charValue);



    }
}
